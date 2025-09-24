package com.malism.widget.mvi

interface StateChange

class SuccessState<T>(val data: T): StateChange
class FailState<T>(val data: T): StateChange
