package com.sriyank.transitionanimations
import androidx.appcompat.app.AppCompatActivity
import android.os.Bundle
import android.transition.*
import android.view.View
import android.view.ViewGroup
import android.view.animation.LinearInterpolator

class MainActivity : AppCompatActivity() {

	private lateinit var scene1: Scene
	private lateinit var scene2: Scene
	private lateinit var currentScene: Scene
	private lateinit var transition: Transition
	private lateinit var transitionSet: TransitionSet

	override fun onCreate(savedInstanceState: Bundle?) {
		super.onCreate(savedInstanceState)
		setContentView(R.layout.activity_main)
		val sceneRoot = findViewById<ViewGroup>(R.id.sceneRootFrameLayout)
		scene1 = Scene.getSceneForLayout(sceneRoot, R.layout.scene1, this)
		scene2 = Scene.getSceneForLayout(sceneRoot, R.layout.scene2, this)

		scene1.enter()
		currentScene = scene1

		transition = TransitionInflater.from(this).inflateTransition(R.transition.example_4)

		val cbTransition = ChangeBounds()
		cbTransition.duration = 500
		cbTransition.interpolator = LinearInterpolator()

		val fadeInTransition = Fade(Fade.IN)
		fadeInTransition.duration = 260
		fadeInTransition.startDelay = 400
		fadeInTransition.addTarget(R.id.txvTitle)

		val fadeOutTransition = Fade(Fade.OUT)
		fadeOutTransition.duration = 60
		fadeOutTransition.addTarget(R.id.txvTitle)

		transitionSet = TransitionSet()
		transitionSet.ordering = TransitionSet.ORDERING_TOGETHER

		transitionSet.addTransition(cbTransition)
		transitionSet.addTransition(fadeInTransition)
		transitionSet.addTransition(fadeOutTransition)
	}

	fun onClick(view: View) {

		currentScene = if (currentScene === scene1) {
			TransitionManager.go(scene2, transition)
			scene2
		} else {
			TransitionManager.go(scene1, transition)
			scene1
		}
	}
}
