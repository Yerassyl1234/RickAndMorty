package com.example.rickandmorty.core.common.mvi

fun interface Reducer<State : MviState, Intent : MviIntent> {
    fun reduce(state: State, intent: Intent): State
}