"""
Game lifecycle orchestration for the brick breaker game.

This module contains the main Game class which orchestrates the game's
lifecycle, including initialization, main game loop, and cleanup.
"""

import pygame
from typing import List, Tuple
from .ball import Ball
from .paddle import Paddle
from .brick import Brick
from .collision import (
    check_collision,
    handle_ball_brick_collision,
    handle_ball_paddle_collision,
    handle_wall_collision
)
from .score import Score


class Game:
    """Main game class that orchestrates the brick breaker game lifecycle."""

    def __init__(self, screen_width: int = 800, screen_height: int = 600) -> None:
        """
        Initialize the game with default settings.

        Args:
            screen_width: Width of the game screen (default: 800)
            screen_height: Height of the game screen (default: 600)
        """
        # Initialize pygame
        pygame.init()
        
        # Game configuration
        self.screen_width = screen_width
        self.screen_height = screen_height
        self.screen = pygame.display.set_mode((screen_width, screen_height))
        pygame.display.set_caption("Brick Breaker")
        
        # Game entities
        self.ball = Ball(400, 300, 5, -5)
        self.paddle = Paddle(360, 550)
        self.bricks: List[Brick] = []
        self.score = Score()
        
        # Game state
        self.clock = pygame.time.Clock()
        self.running = False
        
        # Create initial bricks
        self._create_bricks()

    def _create_bricks(self) -> None:
        """Create the initial set of bricks for the game."""
        # Clear existing bricks
        self.bricks.clear()
        
        # Define brick parameters
        brick_width = 75
        brick_height = 20
        brick_padding = 5
        rows = 5
        cols = 10
        
        # Create bricks in a grid pattern
        for row in range(rows):
            for col in range(cols):
                x = col * (brick_width + brick_padding) + brick_padding
                y = row * (brick_height + brick_padding) + brick_padding + 50
                brick = Brick(x, y, brick_width, brick_height)
                self.bricks.append(brick)

    def run(self) -> None:
        """
        Run the main game loop.
        
        This method controls the game flow, handling events, updating game
        state, and rendering the display.
        """
        self.running = True
        
        while self.running:
            # Handle events
            for event in pygame.event.get():
                if event.type == pygame.QUIT:
                    self.running = False
                    
            # Handle paddle movement
            keys = pygame.key.get_pressed()
            if keys[pygame.K_LEFT]:
                self.paddle.move("left")
            if keys[pygame.K_RIGHT]:
                self.paddle.move("right")
                
            # Keep paddle in bounds
            self.paddle.keep_in_bounds(self.screen_width)
            
            # Move the ball
            self.ball.move()
            
            # Handle wall collisions
            handle_wall_collision(self.ball, self.screen_width, self.screen_height)
            
            # Handle paddle collision
            if check_collision(self.ball, self.paddle):
                handle_ball_paddle_collision(self.ball, self.paddle)
            
            # Handle brick collisions
            for brick in self.bricks[:]:  # Iterate over a copy to allow removal
                if check_collision(self.ball, brick):
                    handle_ball_brick_collision(self.ball, brick)
                    # Update score when a brick is hit
                    self.score.update(10)
            
            # Check win condition
            bricks_destroyed = sum(1 for brick in self.bricks if not brick.alive)
            if self.score.is_win(bricks_destroyed, len(self.bricks)):
                print("Congratulations! You won!")
                self.running = False
                
            # Check loss condition
            if self.score.is_loss(self.ball.rect.y, self.screen_height):
                print("Game Over! You lost!")
                self.running = False
            
            # Draw everything
            self.screen.fill((0, 0, 0))  # Clear screen with black
            
            # Draw paddle
            pygame.draw.rect(self.screen, (255, 255, 255), self.paddle.rect)
            
            # Draw ball
            pygame.draw.rect(self.screen, (255, 255, 255), self.ball.rect)
            
            # Draw bricks
            for brick in self.bricks:
                if brick.alive:
                    pygame.draw.rect(self.screen, (255, 0, 0), brick.rect)
            
            # Draw score
            font = pygame.font.Font(None, 36)
            score_text = font.render(f"Score: {self.score.value}", True, (255, 255, 255))
            self.screen.blit(score_text, (10, 10))
            
            # Update display
            pygame.display.flip()
            
            # Cap the frame rate
            self.clock.tick(60)
            
        # Clean up
        pygame.quit()