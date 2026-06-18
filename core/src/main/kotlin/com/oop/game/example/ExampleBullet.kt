package com.oop.game.example

import com.badlogic.gdx.Gdx
import com.badlogic.gdx.graphics.Texture
import com.badlogic.gdx.graphics.g2d.SpriteBatch
import com.oop.game.GameObject

class ExampleBullet(
    x: Float,
    y: Float,
    private val dirX: Float, //가로 방향 (-1왼, 0정지, 1오)
    private val dirY: Float // 상동
): GameObject(
    x, y, 40f, 40f) {

    private var lifeTime = 10.0f
    private var alive = true // 💡 실제 상태를 저장할 변수

    // 💡 부모의 함수를 재정의해서 내 'alive' 변수 값을 알려줌
    override fun isAlive(): Boolean {
        return alive //
    }

    override fun update(delta: Float) {
        // 이동 로직 (기존 유지)
        x += 0 // 90 * dirX * delta // dirX, dirY하면 -방향으로도 움직일 수 있음. 전엔 못 했음, 내려가게만 하기 위해 0으로 설정. 혹시 몰라서 뒤에 남겨 놓음.
        y += 500 * dirY * delta
        /* dirX, dirY는 이동하는 내내 유지,
        randomDirX, randomDirY는 처음에 정해지는 랜덤 값. 값은 같음. 이용되는 순간, 범위가 다름.
         */


        // 3초 타이머 설정하기
        lifeTime -= delta
        if (lifeTime <= 0) {
            alive = false // 💡 시간이 다 되면 변수를 false로 바꿈!
        }

    }



    private val texture = Texture(Gdx.files.internal("enemyBullet.png"))


    override fun draw(batch: SpriteBatch) {
        batch.draw(texture, x, y, width, height)
    }

    override fun dispose() {
        texture.dispose()
    }


}