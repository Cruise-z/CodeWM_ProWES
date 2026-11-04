"""
Game lifecycle orchestration for the Brick Breaker game.

This module manages the main game loop, initializes game components,
and coordinates the interaction between game entities.
"""

from typing import List, Optional
from .ball import Ball
from .paddle import Paddle
from .brick import Brick
from .collision import check_collision, handle_ball_collision
from .score import Score


class Game:
    """
    Main game class that orchestrates the Brick Breaker game lifecycle.
    
    This class manages the game state, initializes all components,
    and runs the main game loop.
    """
    
    def __init__(self, 
                 ball_x: float = 400, 
                 ball_y: float = 300,
                 paddle_x: float = 350,
                 paddle_y: float = 550,
                 brick_rows: int = 5,
                 brick_cols: int = 10) -> None:
        """
        Initialize the game with default parameters.
        
        Args:
            ball_x: Initial x-coordinate of the ball
            ball_y: Initial y-coordinate of the ball
            paddle_x: Initial x-coordinate of the paddle
            paddle_y: Initial y-coordinate of the paddle
            brick_rows: Number of rows of bricks
            brick_cols: Number of columns of bricks
        """
        # Initialize game components
        self.ball = Ball(ball_x, ball_y)
        self.paddle = Paddle(paddle_x, paddle_y)
        self.bricks: List[Brick] = []
        self.score = Score()
        
        # Create bricks
        self._create_bricks(brick_rows, brick_cols)
    
    def _create_bricks(self, rows: int, cols: int) -> None:
        """
        Create a grid of bricks for the game.
        
        Args:
            rows: Number of rows of bricks
            cols: Number of columns of bricks
        """
        # Define brick properties
        brick_width = 75
        brick_height = 20
        brick_padding = 5
        start_x = 50
        start_y = 50
        
        # Create bricks in a grid pattern
        for row in range(rows):
            for col in range(cols):
                x = start_x + col * (brick_width + brick_padding)
                y = start_y + row * (brick_height + brick_padding)
                self.bricks.append(Brick(x, y, brick_width, brick_height))
    
    def _handle_collisions(self) -> None:
        """
        Check for and handle collisions between the ball and other game entities.
        """
        # Check collision with paddle
        if check_collision(self.ball, self.paddle):
            handle_ball_collision(self.ball, self.paddle)
        
        # Check collision with bricks
        for brick in self.bricks[:]:  # Create a copy to avoid modification during iteration
            if brick.exists and check_collision(self.ball, brick):
                handle_ball_collision(self.ball, brick)
                brick.destroy()
                self.score.update(10)  # Add points for destroying a brick
    
    def _update_game_state(self) -> None:
        """
        Update the game state including ball movement and boundary checks.
        """
        # Move the ball
        self.ball.move()
        
        # Handle collisions
        self._handle_collisions()
        
        # Keep paddle within bounds
        self.paddle.clamp_to_bounds(0, 800)  # Assuming window width is 800
    
    def run(self) -> None:
        """
        Run the main game loop.
        
        This method contains the core game loop that updates the game state,
        handles events, and renders the game.
        """
        # Simple game loop - in a real implementation this would integrate
        # with pygame for proper event handling and rendering
        running = True
        while running:
            # Update game state
            self._update_game_state()
            
            # Check win condition
            if self.score.is_win():
                break
            
            # Check for game over condition (in a more complex implementation)
            # For now we'll just run until win condition is met
            
            # In a real pygame implementation, this would:
            # - Handle pygame events
            # - Render the game objects
            # - Control frame rate
            
            # For this simplified version, we'll just simulate a few iterations
            # to demonstrate the functionality
            break  # Exit after one iteration for testing purposes