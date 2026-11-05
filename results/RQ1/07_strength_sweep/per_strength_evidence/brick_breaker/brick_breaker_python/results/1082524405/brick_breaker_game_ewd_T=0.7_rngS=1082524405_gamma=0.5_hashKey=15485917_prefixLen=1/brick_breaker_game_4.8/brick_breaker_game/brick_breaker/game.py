"""
Game orchestration module for the brick breaker game.

This module coordinates the game lifecycle, including initialization,
main game loop, event handling, updating game state, and rendering.
"""

import pygame
from typing import List, Optional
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
    """
    Main game class that orchestrates the brick breaker gameplay.
    
    This class manages the game loop, handles user input, updates game
    state, and renders the game world.
    """

    def __init__(self, screen_width: int = 800, screen_height: int = 600) -> None:
        """
        Initialize the game with default screen dimensions.
        
        Args:
            screen_width: Width of the game screen (default: 800)
            screen_height: Height of the game screen (default: 600)
        """
        self.screen_width = screen_width
        self.screen_height = screen_height
        self.running = False
        
        # Initialize pygame
        pygame.init()
        
        # Create game window
        self.screen = pygame.display.set_mode((screen_width, screen_height))
        pygame.display.set_caption("Brick Breaker")
        
        # Create clock for controlling frame rate
        self.clock = pygame.time.Clock()
        
        # Initialize game entities
        self.ball = None
        self.paddle = None
        self.bricks = []
        self.score = None
        
        # Initialize game components
        self._initialize_game()

    def _initialize_game(self) -> None:
        """Initialize all game components."""
        # Create ball at center of screen
        self.ball = Ball(
            x=self.screen_width // 2,
            y=self.screen_height // 2
        )
        
        # Create paddle at bottom center
        self.paddle = Paddle(
            x=self.screen_width // 2,
            y=self.screen_height - 50
        )
        
        # Create bricks in a grid pattern
        self.bricks = []
        brick_rows = 5
        brick_cols = 10
        brick_width = 75
        brick_height = 20
        brick_padding = 5
        start_x = (self.screen_width - (brick_cols * (brick_width + brick_padding))) // 2
        start_y = 50
        
        colors = [
            (255, 0, 0),    # Red
            (255, 165, 0),  # Orange
            (255, 255, 0),  # Yellow
            (0, 255, 0),    # Green
            (0, 0, 255)     # Blue
        ]
        
        for row in range(brick_rows):
            for col in range(brick_cols):
                x = start_x + col * (brick_width + brick_padding)
                y = start_y + row * (brick_height + brick_padding)
                color = colors[row % len(colors)]
                brick = Brick(x, y, brick_width, brick_height, color)
                self.bricks.append(brick)
        
        # Initialize score tracker
        self.score = Score()
        self.score.set_total_bricks(len(self.bricks))

    def _handle_events(self) -> None:
        """Handle pygame events such as keyboard input and window closing."""
        for event in pygame.event.get():
            if event.type == pygame.QUIT:
                self.running = False

    def _update(self) -> None:
        """Update game state including ball movement, collisions, and score."""
        # Move the ball
        self.ball.move()
        
        # Handle wall collisions
        horizontal_bounce, vertical_bounce, bottom_collision = handle_wall_collisions(
            self.ball.rect,
            self.screen_width,
            self.screen_height
        )
        
        # Apply wall bounces
        if horizontal_bounce:
            self.ball.bounce(horizontal=True)
        if vertical_bounce:
            self.ball.bounce(vertical=True)
        
        # Check if ball is below screen (loss condition)
        if bottom_collision:
            if self.score.is_loss(self.ball.y, self.screen_height):
                self.running = False
                return
        
        # Move the paddle
        keys = pygame.key.get_pressed()
        direction = 0
        if keys[pygame.K_LEFT]:
            direction = -1
        elif keys[pygame.K_RIGHT]:
            direction = 1
        self.paddle.move(direction)
        
        # Keep paddle in bounds
        self.paddle.keep_in_bounds(self.screen_width)
        
        # Check for ball-paddle collision
        horizontal_bounce, vertical_bounce = handle_ball_paddle_collision(
            self.ball.rect,
            self.paddle.rect
        )
        if horizontal_bounce or vertical_bounce:
            self.ball.bounce(horizontal=horizontal_bounce, vertical=vertical_bounce)
        
        # Check for ball-brick collisions
        for brick in self.bricks:
            if not brick.destroyed:
                horizontal_bounce, vertical_bounce = handle_ball_brick_collision(
                    self.ball.rect,
                    brick.rect
                )
                if horizontal_bounce or vertical_bounce:
                    brick.destroy()
                    self.score.increment_bricks_destroyed()
                    self.score.update()
                    
                    # Apply bounce direction
                    self.ball.bounce(horizontal=horizontal_bounce, vertical=vertical_bounce)
        
        # Check for win condition
        if self.score.is_win():
            self.running = False

    def _draw(self) -> None:
        """Draw all game elements to the screen."""
        # Fill screen with black
        self.screen.fill((0, 0, 0))
        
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
            if not brick.destroyed:
                pygame.draw.rect(
                    self.screen,
                    brick.color,
                    brick.rect
                )
        
        # Draw score
        font = pygame.font.Font(None, 36)
        score_text = font.render(f"Score: {self.score.score}", True, (255, 255, 255))
        self.screen.blit(score_text, (10, 10))
        
        # Draw bricks remaining
        bricks_text = font.render(f"Bricks: {self.score.total_bricks - self.score.bricks_destroyed}", True, (255, 255, 255))
        self.screen.blit(bricks_text, (10, 50))
        
        # Update display
        pygame.display.flip()

    def run(self) -> None:
        """
        Run the main game loop.
        
        This method controls the game execution cycle including
        event handling, state updates, and rendering.
        """
        self.running = True
        
        while self.running:
            self._handle_events()
            self._update()
            self._draw()
            
            # Control game speed
            self.clock.tick(60)
        
        # Clean up pygame
        pygame.quit()