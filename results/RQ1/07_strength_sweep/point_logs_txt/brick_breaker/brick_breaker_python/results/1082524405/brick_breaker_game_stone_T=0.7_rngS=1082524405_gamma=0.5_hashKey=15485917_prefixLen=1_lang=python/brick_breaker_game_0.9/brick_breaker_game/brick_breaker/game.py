"""
Game lifecycle orchestration for the Brick Breaker game.

This module manages the main game loop, coordinating the ball, paddle,
bricks, and score systems to create a complete game experience.
"""

import pygame
from typing import List, Tuple
from .ball import Ball
from .paddle import Paddle
from .brick import Brick
from .collision import (
    ball_paddle_collision,
    ball_wall_collision,
    ball_brick_collision
)
from .score import Score


class Game:
    """
    Main game class that orchestrates the Brick Breaker game lifecycle.
    
    This class manages the game state, updates game entities, and handles
    the main game loop.
    """
    
    def __init__(self, screen_width: float = 800.0, screen_height: float = 600.0) -> None:
        """
        Initialize the game with default settings.
        
        Args:
            screen_width (float): Width of the game screen. Defaults to 800.0.
            screen_height (float): Height of the game screen. Defaults to 600.0.
        """
        # Screen dimensions
        self.screen_width = screen_width
        self.screen_height = screen_height
        
        # Game entities
        self.ball = Ball(
            x=screen_width / 2,
            y=screen_height / 2,
            radius=5.0,
            speed=3.0,
            angle=45.0
        )
        
        self.paddle = Paddle(
            x=screen_width / 2 - 50,
            y=screen_height - 30,
            width=100.0,
            height=10.0,
            speed=5.0
        )
        
        # Initialize bricks
        self.bricks: List[Brick] = []
        self._initialize_bricks()
        
        # Score system
        self.score = Score(initial_score=0)
        
        # Game state
        self.lives = 3
        self.running = False
        
        # Pygame initialization (for compatibility with existing tests)
        pygame.init()

    def _initialize_bricks(self) -> None:
        """Initialize the brick layout."""
        brick_rows = 5
        brick_cols = 10
        brick_width = 75.0
        brick_height = 20.0
        brick_padding = 5.0
        brick_offset_x = (self.screen_width - (brick_cols * (brick_width + brick_padding))) / 2
        brick_offset_y = 50.0
        
        for row in range(brick_rows):
            for col in range(brick_cols):
                x = brick_offset_x + col * (brick_width + brick_padding)
                y = brick_offset_y + row * (brick_height + brick_padding)
                brick = Brick(x, y, brick_width, brick_height, 10)
                self.bricks.append(brick)

    def _handle_collisions(self) -> None:
        """Handle all collision scenarios in the game."""
        # Ball-wall collisions
        wall_collisions = ball_wall_collision(
            self.ball.x, self.ball.y, self.ball.radius,
            self.screen_width, self.screen_height
        )
        
        # Handle wall collisions
        if 'left' in wall_collisions or 'right' in wall_collisions:
            self.ball.bounce('horizontal')
        if 'top' in wall_collisions:
            self.ball.bounce('vertical')
        if 'bottom' in wall_collisions:
            # Player loses a life
            self.lives -= 1
            # Reset ball position
            self.ball.x = self.screen_width / 2
            self.ball.y = self.screen_height / 2
            # Reset ball angle
            self.ball.angle = 45.0
            self.ball.angle_rad = 45.0
            self.ball.velocity_x = self.ball.speed * pygame.math.Vector2(1, 0).x
            self.ball.velocity_y = self.ball.speed * pygame.math.Vector2(1, 0).y

        # Ball-paddle collision
        if ball_paddle_collision(
            self.ball.x, self.ball.y, self.ball.radius,
            self.paddle.x, self.paddle.y, self.paddle.width, self.paddle.height
        ):
            self.ball.bounce('vertical')

        # Ball-brick collisions
        for brick in self.bricks:
            if not brick.destroyed and ball_brick_collision(
                self.ball.x, self.ball.y, self.ball.radius,
                brick.x, brick.y, brick.width, brick.height
            ):
                brick.destroy()
                self.score.update(brick.points)
                self.ball.bounce('vertical')
                break  # Only handle one collision per frame

    def _update_game_state(self) -> None:
        """Update all game elements."""
        # Move the ball
        self.ball.move()
        
        # Handle collisions
        self._handle_collisions()
        
        # Check win condition
        if self.score.is_win(len([b for b in self.bricks if not b.destroyed])):
            self.running = False

    def run(self) -> str:
        """
        Run the main game loop.
        
        Returns:
            str: A message indicating the game has ended.
        """
        self.running = True
        
        while self.running:
            # Handle events (needed for pygame compatibility)
            for event in pygame.event.get():
                if event.type == pygame.QUIT:
                    self.running = False
            
            # Update game state
            self._update_game_state()
            
            # Check loss condition
            if self.score.is_loss(self.lives):
                self.running = False
                
        return "Game ended"