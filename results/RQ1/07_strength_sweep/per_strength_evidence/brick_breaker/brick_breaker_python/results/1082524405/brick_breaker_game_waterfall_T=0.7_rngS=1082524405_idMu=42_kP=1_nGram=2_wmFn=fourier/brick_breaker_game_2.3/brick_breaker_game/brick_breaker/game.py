"""
Game lifecycle orchestration for the brick breaker game.

This module manages the main game loop, coordinating the behavior of
the ball, paddle, bricks, and score system.
"""

import pygame
from typing import List, Optional
from .ball import Ball
from .paddle import Paddle
from .brick import Brick
from .collision import (
    handle_ball_paddle_collision,
    handle_ball_brick_collision,
    handle_wall_collisions
)
from .score import Score


class Game:
    """Main game class that orchestrates the brick breaker gameplay."""

    def __init__(self, screen_width: int = 800, screen_height: int = 600) -> None:
        """
        Initialize the game with default screen dimensions.

        Args:
            screen_width: Width of the game screen (default: 800)
            screen_height: Height of the game screen (default: 600)
        """
        self.screen_width = screen_width
        self.screen_height = screen_height
        self.screen = pygame.display.set_mode((screen_width, screen_height))
        pygame.display.set_caption("Brick Breaker")
        
        # Initialize game components
        self.ball = Ball(screen_width // 2, screen_height // 2)
        self.paddle = Paddle(screen_width // 2, screen_height - 50)
        self.bricks: List[Brick] = []
        self.score = Score()
        
        # Create initial bricks
        self._create_bricks()
        
        # Game state
        self.running = False

    def _create_bricks(self) -> None:
        """Create the initial set of bricks."""
        brick_width = 75
        brick_height = 20
        brick_padding = 5
        rows = 5
        cols = 10
        
        for row in range(rows):
            for col in range(cols):
                x = col * (brick_width + brick_padding) + brick_padding
                y = row * (brick_height + brick_padding) + 50
                brick = Brick(x, y)
                self.bricks.append(brick)

    def run(self) -> None:
        """
        Run the main game loop.
        
        This method initializes the pygame environment and manages
        the game lifecycle including event handling, updating game state,
        and rendering graphics.
        """
        pygame.init()
        self.running = True
        
        clock = pygame.time.Clock()
        
        while self.running:
            # Handle events
            for event in pygame.event.get():
                if event.type == pygame.QUIT:
                    self.running = False
                    
            # Handle continuous key presses for paddle movement
            keys = pygame.key.get_pressed()
            if keys[pygame.K_LEFT]:
                self.paddle.move(-1)
            if keys[pygame.K_RIGHT]:
                self.paddle.move(1)
                
            # Keep paddle in bounds
            self.paddle.keep_in_bounds(self.screen_width)
            
            # Update ball position
            self.ball.move()
            
            # Handle collisions
            # Wall collisions
            handle_wall_collisions(self.ball, self.screen_width, self.screen_height)
            
            # Ball-paddle collision
            handle_ball_paddle_collision(self.ball, self.paddle)
            
            # Ball-brick collisions
            for brick in self.bricks:
                if handle_ball_brick_collision(self.ball, brick):
                    self.score.update()
                    
            # Check win condition
            if self.score.is_win(self.bricks):
                print("You Win!")
                self.running = False
                
            # Check lose condition
            if self.score.is_game_over():
                print("Game Over!")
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
                self.paddle.rect
            )
            
            # Draw bricks
            for brick in self.bricks:
                if not brick.destroyed:
                    pygame.draw.rect(
                        self.screen,
                        brick.color,
                        brick.rect
                    )
            
            # Draw score
            font = pygame.font.Font(None, 36)
            score_text = font.render(f"Score: {self.score.value}", True, (255, 255, 255))
            self.screen.blit(score_text, (10, 10))
            
            # Draw lives
            lives_text = font.render(f"Lives: {self.score.lives}", True, (255, 255, 255))
            self.screen.blit(lives_text, (10, 50))
            
            pygame.display.flip()
            clock.tick(60)
            
        pygame.quit()