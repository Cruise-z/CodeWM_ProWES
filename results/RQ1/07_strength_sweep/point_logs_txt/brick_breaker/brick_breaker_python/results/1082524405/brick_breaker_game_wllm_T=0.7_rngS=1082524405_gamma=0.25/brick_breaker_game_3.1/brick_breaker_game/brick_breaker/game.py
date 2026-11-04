"""
Game lifecycle orchestration for the Brick Breaker game.

This module manages the main game loop, coordinates all game entities,
and handles the overall game state and flow.
"""

import pygame
from typing import List
from .ball import Ball
from .paddle import Paddle
from .brick import Brick
from .collision import (
    check_collision,
    handle_ball_paddle_collision,
    handle_ball_brick_collision,
    handle_wall_collisions
)
from .score import Score


class Game:
    """Orchestrates the Brick Breaker game lifecycle and state management."""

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
        
        # Initialize game entities
        self.ball = Ball(screen_width // 2, screen_height // 2)
        self.paddle = Paddle(screen_width // 2, screen_height - 50)
        
        # Create bricks
        self.bricks: List[Brick] = []
        self._create_bricks()
        
        # Initialize score
        self.score = Score()
        
        # Game state
        self.running = False

    def _create_bricks(self) -> None:
        """Create and position the bricks at the top of the screen."""
        brick_width = 75
        brick_height = 20
        brick_padding = 5
        bricks_per_row = self.screen_width // (brick_width + brick_padding)
        rows = 5
        
        for row in range(rows):
            for col in range(bricks_per_row):
                x = col * (brick_width + brick_padding) + brick_padding
                y = row * (brick_height + brick_padding) + brick_padding + 50
                brick = Brick(x, y)
                self.bricks.append(brick)

    def run(self) -> None:
        """
        Run the main game loop.
        
        This method handles event processing, updates game state,
        and renders the game frame by frame.
        """
        self.running = True
        clock = pygame.time.Clock()
        
        while self.running:
            # Process events
            for event in pygame.event.get():
                if event.type == pygame.QUIT:
                    self.running = False
                    
            # Handle input for paddle movement
            keys = pygame.key.get_pressed()
            if keys[pygame.K_LEFT]:
                self.paddle.move('left', self.screen_width)
            if keys[pygame.K_RIGHT]:
                self.paddle.move('right', self.screen_width)
                
            # Update game state
            self._update()
            
            # Render everything
            self._render()
            
            # Control game speed
            clock.tick(60)

    def _update(self) -> None:
        """Update all game entities and handle collisions."""
        # Move the ball
        self.ball.move()
        
        # Handle collisions
        handle_wall_collisions(self.ball, self.screen_width, self.screen_height)
        
        # Check collision with paddle
        handle_ball_paddle_collision(self.ball, self.paddle)
        
        # Check collisions with bricks
        for brick in self.bricks:
            if handle_ball_brick_collision(self.ball, brick):
                # Update score when a brick is destroyed
                self.score.update(self.bricks)
                
        # Check if ball is out of bounds (bottom of screen)
        if self.ball.rect.bottom >= self.screen_height:
            self.score.lose_life()
            # Reset ball position
            self.ball = Ball(self.screen_width // 2, self.screen_height // 2)

    def _render(self) -> None:
        """Render all game elements to the screen."""
        # Fill the screen with black
        self.screen.fill((0, 0, 0))
        
        # Draw the ball
        pygame.draw.circle(
            self.screen,
            (255, 255, 255),
            (self.ball.rect.centerx, self.ball.rect.centery),
            self.ball.radius
        )
        
        # Draw the paddle
        pygame.draw.rect(
            self.screen,
            (0, 255, 0),
            self.paddle.rect
        )
        
        # Draw the bricks
        for brick in self.bricks:
            if not brick.destroyed:
                pygame.draw.rect(
                    self.screen,
                    brick.color,
                    brick.rect
                )
        
        # Update display
        pygame.display.flip()