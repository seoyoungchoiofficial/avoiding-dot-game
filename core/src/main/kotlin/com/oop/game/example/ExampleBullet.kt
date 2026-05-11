package com.oop.game.example

import com.badlogic.gdx.Gdx
import com.badlogic.gdx.graphics.Texture
import com.badlogic.gdx.graphics.g2d.SpriteBatch
import com.oop.game.GameObject

class ExampleBullet(
    x: Float,
    y: Float,
): GameObject(
   x,y,40f, 40f) {

    private var lifeTime = 3.0f
    private var alive = true // 💡 실제 상태를 저장할 변수

    // 💡 부모의 함수를 재정의해서 내 'alive' 변수 값을 알려줌
    override fun isAlive(): Boolean {
        return alive
    }

    override fun update(delta: Float) {
        // 이동 로직 (기존 유지)
        x += 150 * delta
        y += 150 * delta

        // 3초 타이머
        lifeTime -= delta
        if (lifeTime <= 0) {
            alive = false // 💡 시간이 다 되면 변수를 false로 바꿈!
        }

    }



    private val texture = Texture(Gdx.files.internal("bullet.png"))


    override fun draw(batch: SpriteBatch) {
        batch.draw(texture, x, y, width, height)
    }

    override fun dispose() {
        texture.dispose()
    }


}