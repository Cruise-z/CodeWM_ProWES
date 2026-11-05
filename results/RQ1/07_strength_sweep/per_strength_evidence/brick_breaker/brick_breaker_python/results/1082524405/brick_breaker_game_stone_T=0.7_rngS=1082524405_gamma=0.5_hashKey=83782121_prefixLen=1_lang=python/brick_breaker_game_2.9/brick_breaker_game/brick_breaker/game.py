"""
Game lifecycle orchestration for the Brick Breaker game.

This module coordinates the main game loop, managing the ball, paddle,
bricks, and score while handling game states and interactions.
"""

from typing import List, Tuple
from .ball import Ball
from .paddle import Paddle
from .brick import Brick
from .collision import (
    check_collision,
    check_paddle_collision,
    handle_wall_collision,
    handle_brick_collision,
    handle_paddle_collision
)
from .score import Score


class Game:
    """
    Main game class that orchestrates the Brick Breaker gameplay.
    
    This class manages the game state, updates game objects, and handles
    the main game loop and interactions between game entities.
    """

    def __init__(self, screen_width: float = 800.0, screen_height: float = 600.0):
        """
        Initialize the game with default settings.
        
        Args:
            screen_width (float): Width of the game screen. Defaults to 800.0.
            screen_height (float): Height of the game screen. Defaults to 600.0.
        """
        self.screen_width = screen_width
        self.screen_height = screen_height
        
        # Initialize game objects
        self.ball = Ball(
            x=screen_width / 2,
            y=screen_height / 2,
            radius=10.0
        )
        
        self.paddle = Paddle(
            x=screen_width / 2 - 50,
            y=screen_height - 50,
            width=100.0,
            height=10.0
        )
        
        # Create bricks in a grid pattern
        self.bricks: List[Brick] = []
        brick_rows = 5
        brick_cols = 10
        brick_width = 75.0
        brick_height = 20.0
        brick_padding = 5.0
        brick_offset_x = 50.0
        brick_offset_y = 50.0
        
        for row in range(brick_rows):
            for col in range(brick_cols):
                x = brick_offset_x + col * (brick_width + brick_padding)
                y = brick_offset_y + row * (brick_height + brick_padding)
                # Assign different point values based on row
                points = 10 * (row + 1)
                self.bricks.append(Brick(x, y, brick_width, brick_height, points))
        
        self.score = Score()

    def run(self) -> None:
        """
        Run the main game loop.
        
        This method continuously updates the game state, handles collisions,
        and checks for win/loss conditions until the game ends.
        """
        # Simple game loop - in a real implementation this would use pygame
        # and handle events, rendering, etc.
        running = True
        while running:
            # Update ball position
            self.ball.move()
            
            # Handle wall collisions
            handle_wall_collision(self.ball, self.screen_width, self.screen_height)
            
            # Check paddle collision
            if check_paddle_collision(self.ball, self.paddle):
                handle_paddle_collision(self.ball, self.paddle)
            
            # Check brick collisions
            for brick in self.bricks:
                if not brick.destroyed and check_collision(self.ball, brick):
                    handle_brick_collision(self.ball, brick)
                    break  # Only handle one collision per frame
            
            # Update score based on destroyed bricks
            self.score.update(self.bricks)
            
            # Check win condition
            if self.score.is_win(self.bricks):
                print("Congratulations! You won!")
                running = False
                
            # Check loss condition
            if self.score.is_loss(self.ball.y, self.screen_height):
                print("Game Over! You lost.")
                running = False
                
            # In a full implementation, this would include:
            # - Event handling for user input
            # - Rendering the game state
            # - Frame rate control
            
            # For simplicity in this test environment, we'll just simulate
            # a few iterations
            if self.ball.y > self.screen_height:
                running = False

    def reset(self) -> None:
        """
        Reset the game to its initial state.
        
        This method reinitializes all game objects to their starting positions
        and resets the score.
        """
        # Reinitialize ball
        self.ball = Ball(
            x=self.screen_width / 2,
            y=self.screen_height / 2,
            radius=10.0
        )
        
        # Reinitialize paddle
        self.paddle = Paddle(
            x=self.screen_width / 2 - 50,
            y=self.screen_height - 50,
            width=100.0,
            height=10.0
        )
        
        # Reinitialize bricks
        self.bricks.clear()
        brick_rows = 5
        brick_cols = 10
        brick_width = 75.0
        brick_height = 20.0
        brick_padding = 5.0
        brick_offset_x = 50.0
        brick_offset_y = 50.0
        
        for row in range(brick_rows):
            for col in range(brick_cols):
                x = brick_offset_x + col * (brick_width + brick_padding)
                y = brick_offset_y + row * (brick_height + brick_padding)
                # Assign different point values based on row
                points = 10 * (row + 1)
                self.bricks.append(Brick(x, y, brick_width, brick_height, points))
        
        # Reset score
        self.score = Score()