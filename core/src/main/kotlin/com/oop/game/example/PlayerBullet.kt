package com.oop.game.example // 1. 패키지 경로가 같아야 함

import com.badlogic.gdx.Gdx
import com.badlogic.gdx.graphics.Texture
import com.badlogic.gdx.graphics.g2d.SpriteBatch
import com.oop.game.GameObject

class PlayerBullet (
    x: Float,
    y: Float,
    private val dirX: Float,
    private val dirY: Float
    ): GameObject(x, y, 20f, 20f) { // 💡 플레이어 총알 크기는 20x20으로 조금 작게 설정 가능

        private var lifeTime = 3.0f // 수명 3초
        private var alive = true

        override fun isAlive(): Boolean {
            return alive
        }

        override fun update(delta: Float) {
            // 💡 직선 발사이므로 x는 고정, 위로 날아가도록 speed를 600 정도로 조정
            x += 600 * dirX * delta
            y += 600 * dirY * delta

            lifeTime -= delta
            if (lifeTime <= 0) {
                alive = false
            }
        }

        // 💡 플레이어 총알 전용 이미지 (core/src/main/resources/ 에 playerBullet.png가 있어야 함)
        private val texture = Texture(Gdx.files.internal("playerBullet.png"))

        override fun draw(batch: SpriteBatch) {
            batch.draw(texture, x, y, width, height)
        }

        override fun dispose() {
            texture.dispose()
        }
    }