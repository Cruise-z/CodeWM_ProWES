"""
Game lifecycle orchestration for the Brick Breaker game.

This module manages the overall game flow, including initialization,
main game loop, and coordination of game entities.
"""

import pygame
from typing import List, Optional
from .ball import Ball
from .paddle import Paddle
from .brick import Brick
from .collision import ball_paddle_collision, ball_brick_collision
from .score import Score


class Game:
    """Orchestrates the Brick Breaker game lifecycle and interactions."""

    def __init__(self, screen_width: int = 800, screen_height: int = 600) -> None:
        """
        Initialize the game with screen dimensions and default game entities.

        Args:
            screen_width: Width of the game screen (default: 800)
            screen_height: Height of the game screen (default: 600)
        """
        self.screen_width = screen_width
        self.screen_height = screen_height
        
        # Initialize Pygame
        pygame.init()
        
        # Create the game window
        self.screen = pygame.display.set_mode((screen_width, screen_height))
        pygame.display.set_caption("Brick Breaker")
        
        # Create game entities
        self.ball = Ball(screen_width // 2, screen_height // 2)
        self.paddle = Paddle(screen_width // 2, screen_height - 50)
        
        # Create bricks - 10 rows of 8 bricks each
        self.bricks: List[Brick] = []
        brick_width = 75
        brick_height = 20
        brick_padding = 5
        start_x = (screen_width - (8 * (brick_width + brick_padding))) // 2
        start_y = 50
        
        for row in range(10):
            for col in range(8):
                x = start_x + col * (brick_width + brick_padding)
                y = start_y + row * (brick_height + brick_padding)
                # Alternate colors for visual appeal
                color = (255, 0, 0) if row % 2 == 0 else (0, 255, 0)
                self.bricks.append(Brick(x, y, brick_width, brick_height, color))
        
        # Initialize score
        self.score = Score()
        
        # Game state
        self.lives = 3
        self.running = True
        self.clock = pygame.time.Clock()

    def run(self) -> None:
        """
        Run the main game loop.

        Handles events, updates game state, and renders the game.
        """
        while self.running:
            # Handle events
            for event in pygame.event.get():
                if event.type == pygame.QUIT:
                    self.running = False
            
            # Handle keyboard input for paddle movement
            keys = pygame.key.get_pressed()
            if keys[pygame.K_LEFT]:
                self.paddle.move('left', self.screen_width)
            if keys[pygame.K_RIGHT]:
                self.paddle.move('right', self.screen_width)
            
            # Update ball position
            self.ball.move()
            
            # Ball collision with walls (left/right/top)
            if self.ball.rect.left <= 0 or self.ball.rect.right >= self.screen_width:
                self.ball.bounce('horizontal')
            if self.ball.rect.top <= 0:
                self.ball.bounce('vertical')
            
            # Ball collision with paddle
            if ball_paddle_collision(self.ball.rect, self.paddle.rect):
                self.ball.bounce('vertical')
            
            # Ball collision with bricks
            bricks_to_remove = []
            for brick in self.bricks:
                if not brick.destroyed and ball_brick_collision(self.ball.rect, brick.rect):
                    brick.destroy()
                    bricks_to_remove.append(brick)
                    self.ball.bounce('vertical')
                    self.score.update(10)
            
            # Remove destroyed bricks
            for brick in bricks_to_remove:
                self.bricks.remove(brick)
            
            # Check if ball is out of bounds (bottom of screen)
            if self.ball.rect.bottom >= self.screen_height:
                self.lives -= 1
                if self.lives <= 0:
                    self.running = False
                else:
                    # Reset ball position
                    self.ball.rect.x = self.screen_width // 2
                    self.ball.rect.y = self.screen_height // 2
                    self.ball.speed = [4.0, -4.0]
            
            # Check win condition
            if len([b for b in self.bricks if not b.destroyed]) == 0:
                self.running = False
            
            # Render everything
            self.screen.fill((0, 0, 0))  # Clear screen with black
            
            # Draw ball
            pygame.draw.circle(
                self.screen,
                (255, 255, 255),
                (self.ball.rect.centerx, self.ball.rect.centery),
                self.ball.radius
            )
            
            # Draw paddle
            pygame.draw.rect(self.screen, (255, 255, 255), self.paddle.rect)
            
            # Draw bricks
            for brick in self.bricks:
                if not brick.destroyed:
                    pygame.draw.rect(self.screen, brick.color, brick.rect)
            
            # Draw score
            font = pygame.font.SysFont(None, 36)
            score_text = font.render(f"Score: {self.score.value}", True, (255, 255, 255))
            self.screen.blit(score_text, (10, 10))
            
            # Draw lives
            lives_text = font.render(f"Lives: {self.lives}", True, (255, 255, 255))
            self.screen.blit(lives_text, (10, 50))
            
            # Update display
            pygame.display.flip()
            
            # Cap the frame rate
            self.clock.tick(60)
        
        # Game over screen or exit
        pygame.quit()