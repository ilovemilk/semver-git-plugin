package io.wusa.extension

import groovy.lang.Closure
import org.gradle.api.Action
import org.gradle.api.Project
import org.gradle.util.Configurable

class Branches(val project: Project) : Configurable<Branches> {
    val branch = mutableListOf<Branch>()

    fun branch(configure: Branch.() -> Unit) {
        createAndAddBranch().configure()
    }

    fun branch(closure: Closure<*>): Branch {
        return createAndAddBranch().apply {
            closure.delegate = this
            closure.resolveStrategy = Closure.DELEGATE_FIRST
            closure.call()
        }
    }

    fun branch(action: Action<Branch>): Branch {
        return createAndAddBranch().apply {
            action.execute(this)
        }
    }

    override fun configure(closure: Closure<*>): Branches {
        closure.delegate = this
        closure.resolveStrategy = Closure.DELEGATE_FIRST
        closure.call()
        return this
    }

    private fun createAndAddBranch() = Branch(project).apply {
        branch.add(this)
    }
}