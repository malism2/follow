package com.malism.widget.mvi

interface StateChange

class LoadingState(val tag: Int = 0): StateChange
class FailState(val throwable: Throwable, val tag: Int = 0): StateChange
