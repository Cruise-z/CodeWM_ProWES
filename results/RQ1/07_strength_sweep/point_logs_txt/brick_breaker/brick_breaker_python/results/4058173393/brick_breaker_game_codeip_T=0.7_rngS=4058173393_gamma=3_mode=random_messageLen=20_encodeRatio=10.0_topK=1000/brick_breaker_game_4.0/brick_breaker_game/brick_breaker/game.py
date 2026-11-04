"""Game lifecycle orchestration for the Brick Breaker game."""

import pygame
from typing import List, Optional
from brick_breaker.ball import Ball
from brick_breaker.paddle import Paddle
from brick_breaker.brick import Brick
from brick_breaker.collision import (
    check_collision,
    check_brick_collision,
    handle_ball_paddle_collision,
    handle_ball_brick_collision
)
from brick_breaker.score import Score


class Game:
    """Orchestrates the game lifecycle, including initialization, running, and cleanup."""

    def __init__(self, width: int = 800, height: int = 600, brick_rows: int = 5, brick_cols: int = 10):
        """Initialize the game with default settings.

        Args:
            width: Width of the game window (default: 800).
            height: Height of the game window (default: 600).
            brick_rows: Number of rows of bricks (default: 5).
            brick_cols: Number of columns of bricks (default: 10).
        """
        self.width = width
        self.height = height
        self.brick_rows = brick_rows
        self.brick_cols = brick_cols
        
        # Initialize Pygame
        pygame.init()
        
        # Create the game window
        self.screen = pygame.display.set_mode((width, height))
        pygame.display.set_caption("Brick Breaker")
        
        # Create game entities
        self.ball = Ball(width // 2, height // 2)
        self.paddle = Paddle(width // 2 - 40, height - 30)
        
        # Create bricks
        self.bricks: List[Brick] = []
        self._create_bricks()
        
        # Initialize score
        self.score = Score()
        
        # Game state
        self.lives = 3
        self.running = False

    def _create_bricks(self) -> None:
        """Create the brick layout."""
        brick_width = 75
        brick_height = 20
        padding = 5
        offset_x = (self.width - (brick_cols * (brick_width + padding))) // 2
        offset_y = 50
        
        for row in range(self.brick_rows):
            for col in range(self.brick_cols):
                x = offset_x + col * (brick_width + padding)
                y = offset_y + row * (brick_height + padding)
                brick = Brick(x, y)
                self.bricks.append(brick)

    def run(self) -> None:
        """Run the main game loop."""
        self.running = True
        
        clock = pygame.time.Clock()
        
        while self.running:
            # Handle events
            for event in pygame.event.get():
                if event.type == pygame.QUIT:
                    self.running = False
            
            # Handle paddle movement
            keys = pygame.key.get_pressed()
            if keys[pygame.K_LEFT]:
                self.paddle.move(-1)
            if keys[pygame.K_RIGHT]:
                self.paddle.move(1)
            
            # Move the ball
            self.ball.move()
            
            # Ball collision with walls
            if self.ball.x - self.ball.radius <= 0 or self.ball.x + self.ball.radius >= self.width:
                self.ball.bounce(horizontal=True)
            if self.ball.y - self.ball.radius <= 0:
                self.ball.bounce(vertical=True)
            
            # Ball collision with paddle
            if check_collision(self.ball, self.paddle):
                handle_ball_paddle_collision(self.ball, self.paddle)
            
            # Ball collision with bricks
            bricks_to_remove = []
            for brick in self.bricks:
                if not brick.is_destroyed() and check_brick_collision(self.ball, brick):
                    if handle_ball_brick_collision(self.ball, brick):
                        bricks_to_remove.append(brick)
                        self.score.update(10)
            
            # Remove destroyed bricks
            for brick in bricks_to_remove:
                self.bricks.remove(brick)
            
            # Check win condition
            if self.score.is_win(len([b for b in self.bricks if b.is_destroyed()]), len(self.bricks)):
                print("You Win!")
                self.running = False
            
            # Ball falls below paddle (lose life)
            if self.ball.y > self.height:
                self.lives -= 1
                if self.lives <= 0:
                    print("Game Over!")
                    self.running = False
                else:
                    # Reset ball position
                    self.ball = Ball(self.width // 2, self.height // 2)
            
            # Draw everything
            self.screen.fill((0, 0, 0))  # Clear screen with black
            
            # Draw ball
            pygame.draw.circle(
                self.screen,
                (255, 255, 255),
                (int(self.ball.x), int(self.ball.y)),
                self.ball.radius
            )
            
            # Draw paddle
            pygame.draw.rect(
                self.screen,
                (255, 255, 255),
                self.paddle.rect
            )
            
            # Draw bricks
            for brick in self.bricks:
                if not brick.is_destroyed():
                    pygame.draw.rect(
                        self.screen,
                        brick.color,
                        brick.rect
                    )
            
            # Update display
            pygame.display.flip()
            
            # Control game speed
            clock.tick(60)
        
        # Cleanup
        pygame.quit()