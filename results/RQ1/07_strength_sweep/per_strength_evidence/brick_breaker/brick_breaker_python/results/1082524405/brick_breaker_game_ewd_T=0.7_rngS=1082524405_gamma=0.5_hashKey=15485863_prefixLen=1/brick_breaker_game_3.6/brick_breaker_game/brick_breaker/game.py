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
            
            # Update game state
            self._update()
            
            # Render the display
            self._render()
            
            # Control frame rate
            self.clock.tick(60)
        
        # Cleanup
        pygame.quit()

    def _update(self) -> None:
        """Update game state for one frame."""
        # Move the ball
        self.ball.move()
        
        # Keep paddle in bounds
        self.paddle.keep_in_bounds(self.screen_width)
        
        # Handle wall collisions
        handle_wall_collision(self.ball, self.screen_width, self.screen_height)
        
        # Handle ball-paddle collision
        if check_collision(self.ball, self.paddle):
            handle_ball_paddle_collision(self.ball, self.paddle)
        
        # Handle ball-brick collisions
        bricks_to_destroy = []
        for brick in self.bricks:
            if not brick.alive:
                continue
                
            if check_collision(self.ball, brick):
                handle_ball_brick_collision(self.ball, brick)
                bricks_to_destroy.append(brick)
                self.score.update(10)
        
        # Remove destroyed bricks
        for brick in bricks_to_destroy:
            if brick in self.bricks:
                self.bricks.remove(brick)
        
        # Check win condition
        bricks_destroyed = len([b for b in self.bricks if not b.alive])
        if self.score.is_win(bricks_destroyed, len(self.bricks)):
            # Reset game or show win screen (simplified here)
            self._create_bricks()
            self.ball = Ball(400, 300, 5, -5)
            self.paddle = Paddle(360, 550)
            self.score = Score()
        
        # Check loss condition
        if self.score.is_loss(self.ball.rect.y, self.screen_height):
            # Reset game or show loss screen (simplified here)
            self._create_bricks()
            self.ball = Ball(400, 300, 5, -5)
            self.paddle = Paddle(360, 550)
            self.score = Score()

    def _render(self) -> None:
        """Render the game display."""
        # Fill the screen with black
        self.screen.fill((0, 0, 0))
        
        # Draw the ball
        pygame.draw.rect(self.screen, (255, 255, 255), self.ball.rect)
        
        # Draw the paddle
        pygame.draw.rect(self.screen, (255, 255, 255), self.paddle.rect)
        
        # Draw the bricks
        for brick in self.bricks:
            if brick.alive:
                pygame.draw.rect(self.screen, (255, 0, 0), brick.rect)
        
        # Draw the score
        font = pygame.font.Font(None, 36)
        score_text = font.render(f"Score: {self.score.value}", True, (255, 255, 255))
        self.screen.blit(score_text, (10, 10))
        
        # Update the display
        pygame.display.flip()