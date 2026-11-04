"""
Game lifecycle orchestration for the brick breaker game.

This module manages the main game loop and coordinates all game entities.
"""

import pygame
from typing import List, Optional
from .ball import Ball
from .paddle import Paddle
from .brick import Brick
from .collision import check_collision, resolve_ball_brick_collision, resolve_ball_paddle_collision
from .score import Score


class Game:
    """Manages the overall game lifecycle and coordination of game entities."""

    def __init__(self, screen_width: int = 800, screen_height: int = 600) -> None:
        """
        Initialize the game with default settings.

        Args:
            screen_width: Width of the game window
            screen_height: Height of the game window
        """
        # Initialize pygame
        pygame.init()
        
        # Game window setup
        self.screen_width = screen_width
        self.screen_height = screen_height
        self.screen = pygame.display.set_mode((screen_width, screen_height))
        pygame.display.set_caption("Brick Breaker")
        
        # Game entities
        self.ball = Ball(screen_width // 2, screen_height // 2)
        self.paddle = Paddle(screen_width // 2, screen_height - 50)
        
        # Create bricks - 10 rows of 8 bricks
        self.bricks: List[Brick] = []
        brick_width = 75
        brick_height = 20
        brick_padding = 5
        brick_offset_x = 50
        brick_offset_y = 50
        
        for row in range(10):
            for col in range(8):
                x = brick_offset_x + col * (brick_width + brick_padding)
                y = brick_offset_y + row * (brick_height + brick_padding)
                self.bricks.append(Brick(x, y, brick_width, brick_height))
        
        # Game state
        self.score = Score()
        self.running = True
        self.clock = pygame.time.Clock()

    def run(self) -> None:
        """
        Run the main game loop.

        This method handles events, updates game state, and renders the game.
        """
        while self.running:
            # Handle events
            for event in pygame.event.get():
                if event.type == pygame.QUIT:
                    self.running = False
            
            # Handle input for paddle movement
            keys = pygame.key.get_pressed()
            if keys[pygame.K_LEFT]:
                self.paddle.move(-1)
            if keys[pygame.K_RIGHT]:
                self.paddle.move(1)
            
            # Keep paddle within screen bounds
            paddle_bounds = self.paddle.get_bounds()
            if paddle_bounds[0] < 0:
                self.paddle.x = 0
            if paddle_bounds[2] > self.screen_width:
                self.paddle.x = self.screen_width - self.paddle.width
            
            # Update ball position
            self.ball.move()
            
            # Ball collision with walls
            if self.ball.x - self.ball.radius <= 0 or self.ball.x + self.ball.radius >= self.screen_width:
                self.ball.bounce(horizontal=True)
            if self.ball.y - self.ball.radius <= 0:
                self.ball.bounce(vertical=True)
            
            # Ball collision with paddle
            if check_collision(self.ball, self.paddle):
                resolve_ball_paddle_collision(self.ball, self.paddle)
            
            # Ball collision with bricks
            for brick in self.bricks[:]:  # Create a copy to avoid modification during iteration
                if not brick.destroyed and check_collision(self.ball, brick):
                    resolve_ball_brick_collision(self.ball, brick)
                    self.score.update(10)
                    break  # Only collide with one brick at a time
            
            # Check if ball is below paddle (lose condition)
            if self.ball.y > self.screen_height:
                self.running = False
            
            # Check win condition
            if all(brick.destroyed for brick in self.bricks):
                self.running = False
            
            # Draw everything
            self.screen.fill((0, 0, 0))  # Clear screen with black
            
            # Draw ball
            pygame.draw.circle(
                self.screen, 
                (255, 255, 255), 
                (int(self.ball.x), int(self.ball.y)), 
                int(self.ball.radius)
            )
            
            # Draw paddle
            paddle_bounds = self.paddle.get_bounds()
            pygame.draw.rect(
                self.screen, 
                (255, 255, 255), 
                pygame.Rect(
                    paddle_bounds[0], 
                    paddle_bounds[1], 
                    paddle_bounds[2] - paddle_bounds[0], 
                    paddle_bounds[3] - paddle_bounds[1]
                )
            )
            
            # Draw bricks
            for brick in self.bricks:
                if not brick.destroyed:
                    brick_bounds = brick.get_bounds()
                    pygame.draw.rect(
                        self.screen, 
                        (255, 0, 0), 
                        pygame.Rect(
                            brick_bounds[0], 
                            brick_bounds[1], 
                            brick_bounds[2] - brick_bounds[0], 
                            brick_bounds[3] - brick_bounds[1]
                        )
                    )
            
            # Draw score
            font = pygame.font.Font(None, 36)
            score_text = font.render(f"Score: {self.score.value}", True, (255, 255, 255))
            self.screen.blit(score_text, (10, 10))
            
            # Update display
            pygame.display.flip()
            
            # Control game speed
            self.clock.tick(60)
        
        # Game over screen
        self.screen.fill((0, 0, 0))
        font = pygame.font.Font(None, 72)
        if all(brick.destroyed for brick in self.bricks):
            game_over_text = font.render("You Win!", True, (0, 255, 0))
        else:
            game_over_text = font.render("Game Over", True, (255, 0, 0))
        
        score_text = font.render(f"Final Score: {self.score.value}", True, (255, 255, 255))
        
        self.screen.blit(game_over_text, (self.screen_width//2 - game_over_text.get_width()//2, 
                                          self.screen_height//2 - 50))
        self.screen.blit(score_text, (self.screen_width//2 - score_text.get_width()//2, 
                                      self.screen_height//2 + 50))
        
        pygame.display.flip()
        
        # Wait a bit before closing
        pygame.time.wait(3000)
        
        # Quit pygame
        pygame.quit()