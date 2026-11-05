"""
Game orchestration module for the brick breaker game.

This module coordinates the game lifecycle, including initialization,
main game loop, and cleanup. It manages the ball, paddle, bricks, and score.
"""

import pygame
from typing import List, Tuple
from .ball import Ball
from .paddle import Paddle
from .brick import Brick
from .collision import check_collision
from .score import Score


class Game:
    """Orchestrates the brick breaker game lifecycle."""

    def __init__(self, screen_width: int = 800, screen_height: int = 600) -> None:
        """
        Initialize the game with default screen size.

        Args:
            screen_width: The width of the game screen.
            screen_height: The height of the game screen.
        """
        self.screen_width = screen_width
        self.screen_height = screen_height
        
        # Initialize pygame
        pygame.init()
        
        # Create the game window
        self.screen = pygame.display.set_mode((screen_width, screen_height))
        pygame.display.set_caption("Brick Breaker")
        
        # Create game entities
        self.ball = Ball(screen_width // 2, screen_height // 2, 5, 5)
        self.paddle = Paddle(screen_width // 2 - 50, screen_height - 40, 100, 20)
        
        # Create bricks - 10 rows of 8 bricks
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
                health = 1 if row < 8 else 2
                self.bricks.append(Brick(x, y, brick_width, brick_height, health))
        
        self.score = Score()
        
        # Game state
        self.running = False
        self.clock = pygame.time.Clock()

    def run(self) -> None:
        """
        Run the main game loop.

        This method handles the game loop, event processing, and rendering.
        """
        self.running = True
        
        while self.running:
            # Handle events
            for event in pygame.event.get():
                if event.type == pygame.QUIT:
                    self.running = False
                elif event.type == pygame.KEYDOWN:
                    if event.key == pygame.K_ESCAPE:
                        self.running = False
            
            # Handle continuous key presses for paddle movement
            keys = pygame.key.get_pressed()
            if keys[pygame.K_LEFT]:
                self.paddle.move(-self.paddle.speed)
            if keys[pygame.K_RIGHT]:
                self.paddle.move(self.paddle.speed)
            
            # Keep paddle within screen bounds
            if self.paddle.x < 0:
                self.paddle.x = 0
            if self.paddle.x + self.paddle.width > self.screen_width:
                self.paddle.x = self.screen_width - self.paddle.width
            
            # Move the ball
            self.ball.move()
            
            # Check for collisions with walls
            if self.ball.x <= 0 or self.ball.x >= self.screen_width:
                self.ball.bounce(horizontal=True)
            if self.ball.y <= 0:
                self.ball.bounce(vertical=True)
            
            # Check for collision with paddle
            if check_collision(self.ball, self.paddle):
                self.ball.bounce(vertical=True)
            
            # Check for collision with bricks
            bricks_to_destroy = []
            for brick in self.bricks:
                if check_collision(self.ball, brick) and brick.is_alive:
                    bricks_to_destroy.append(brick)
                    self.ball.bounce(vertical=True)
                    break  # Only handle one collision per frame
            
            # Destroy collided bricks and update score
            for brick in bricks_to_destroy:
                brick.destroy()
                self.score.update(10)
            
            # Check if all bricks are destroyed
            bricks_destroyed = sum(1 for brick in self.bricks if not brick.is_alive)
            if self.score.is_win(bricks_destroyed, len(self.bricks)):
                print("Congratulations! You won!")
                self.running = False
            
            # Check if ball is out of bounds (lose condition)
            if self.ball.y > self.screen_height:
                print("Game Over! You lost.")
                self.running = False
            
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
                (0, 255, 0),
                (self.paddle.x, self.paddle.y, self.paddle.width, self.paddle.height)
            )
            
            # Draw bricks
            for brick in self.bricks:
                if brick.is_alive:
                    color = (255, 0, 0) if brick.health == 2 else (255, 165, 0)
                    pygame.draw.rect(
                        self.screen,
                        color,
                        (brick.x, brick.y, brick.width, brick.height)
                    )
            
            # Draw score
            font = pygame.font.SysFont(None, 36)
            score_text = font.render(f"Score: {self.score.points}", True, (255, 255, 255))
            self.screen.blit(score_text, (10, 10))
            
            # Update display
            pygame.display.flip()
            
            # Control game speed
            self.clock.tick(60)
        
        # Quit pygame when game ends
        pygame.quit()