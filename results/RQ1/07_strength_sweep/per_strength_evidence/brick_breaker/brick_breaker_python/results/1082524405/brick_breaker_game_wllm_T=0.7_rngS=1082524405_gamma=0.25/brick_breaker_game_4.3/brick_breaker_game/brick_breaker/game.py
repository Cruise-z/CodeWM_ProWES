"""
Game lifecycle orchestration for the Brick Breaker game.

This module manages the main game loop, initializes game entities,
and coordinates the overall game state and flow.
"""

import pygame
from typing import List, Tuple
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
    """Orchestrates the overall game state and flow."""

    def __init__(self, screen_width: int = 800, screen_height: int = 600) -> None:
        """
        Initialize the game with default screen dimensions.

        Args:
            screen_width: Width of the game screen (default: 800)
            screen_height: Height of the game screen (default: 600)
        """
        self.screen_width = screen_width
        self.screen_height = screen_height
        self.screen = None
        self.clock = None
        self.running = False
        
        # Initialize game entities
        self.ball = Ball(screen_width // 2, screen_height // 2)
        self.paddle = Paddle(screen_width // 2, screen_height - 50)
        self.bricks = self._create_bricks()
        self.score = Score()

    def _create_bricks(self) -> List[Brick]:
        """
        Create a grid of bricks at the top of the screen.

        Returns:
            List of Brick objects arranged in a grid pattern
        """
        bricks = []
        brick_rows = 5
        brick_cols = 10
        brick_width = 75
        brick_height = 20
        brick_padding = 5
        brick_offset_x = (self.screen_width - (brick_cols * (brick_width + brick_padding))) // 2
        brick_offset_y = 50
        
        colors = [
            (255, 0, 0),   # Red
            (255, 165, 0), # Orange
            (255, 255, 0), # Yellow
            (0, 255, 0),   # Green
            (0, 0, 255),   # Blue
        ]
        
        for row in range(brick_rows):
            color = colors[row % len(colors)]
            for col in range(brick_cols):
                x = brick_offset_x + col * (brick_width + brick_padding)
                y = brick_offset_y + row * (brick_height + brick_padding)
                brick = Brick(x, y, brick_width, brick_height, color)
                bricks.append(brick)
                
        return bricks

    def run(self) -> None:
        """
        Run the main game loop.
        
        Initializes the game environment, runs the game loop until exit,
        and handles cleanup.
        """
        pygame.init()
        self.screen = pygame.display.set_mode((self.screen_width, self.screen_height))
        pygame.display.set_caption("Brick Breaker")
        self.clock = pygame.time.Clock()
        self.running = True
        
        while self.running:
            # Handle events
            for event in pygame.event.get():
                if event.type == pygame.QUIT:
                    self.running = False
                    
            # Handle continuous key presses for paddle movement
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
            self.clock.tick(60)
            
        pygame.quit()

    def _update(self) -> None:
        """
        Update the game state for one frame.
        
        Handles ball movement, collision detection, and game state changes.
        """
        # Move the ball
        self.ball.move()
        
        # Handle collisions
        handle_wall_collisions(self.ball, self.screen_width, self.screen_height)
        handle_ball_paddle_collision(self.ball, self.paddle)
        
        # Check brick collisions
        for brick in self.bricks:
            if handle_ball_brick_collision(self.ball, brick):
                break  # Break to avoid multiple collisions in one frame
                
        # Update score
        self.score.update(self.bricks)

    def _render(self) -> None:
        """
        Render all game entities to the screen.
        """
        # Clear screen
        self.screen.fill((0, 0, 0))
        
        # Draw ball
        pygame.draw.circle(
            self.screen,
            (255, 255, 255),
            self.ball.rect.center,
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
        
        # Update display
        pygame.display.flip()