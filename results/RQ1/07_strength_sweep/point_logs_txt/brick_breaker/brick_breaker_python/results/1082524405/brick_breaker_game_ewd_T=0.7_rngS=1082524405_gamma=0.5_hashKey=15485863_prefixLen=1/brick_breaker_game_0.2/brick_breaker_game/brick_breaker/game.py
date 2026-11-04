"""
Game orchestration module for the Brick Breaker game.

This module coordinates the game lifecycle, managing the ball, paddle,
bricks, and score objects while handling the main game loop.
"""

from typing import List, Tuple
from brick_breaker.ball import Ball
from brick_breaker.paddle import Paddle
from brick_breaker.brick import Brick
from brick_breaker.collision import check_collision
from brick_breaker.score import Score


class Game:
    """
    Main game class that orchestrates the Brick Breaker game.

    This class manages the game state, updates game entities, and
    handles the game loop logic.
    """

    def __init__(self, 
                 screen_width: float = 800.0,
                 screen_height: float = 600.0,
                 ball_radius: float = 10.0,
                 paddle_width: float = 100.0,
                 paddle_height: float = 15.0,
                 brick_rows: int = 5,
                 brick_cols: int = 10,
                 brick_width: float = 75.0,
                 brick_height: float = 20.0):
        """
        Initialize the game with default parameters.

        Args:
            screen_width (float): Width of the game screen. Defaults to 800.0.
            screen_height (float): Height of the game screen. Defaults to 600.0.
            ball_radius (float): Radius of the ball. Defaults to 10.0.
            paddle_width (float): Width of the paddle. Defaults to 100.0.
            paddle_height (float): Height of the paddle. Defaults to 15.0.
            brick_rows (int): Number of rows of bricks. Defaults to 5.
            brick_cols (int): Number of columns of bricks. Defaults to 10.
            brick_width (float): Width of each brick. Defaults to 75.0.
            brick_height (float): Height of each brick. Defaults to 20.0.
        """
        # Store screen dimensions
        self._screen_width = screen_width
        self._screen_height = screen_height
        
        # Initialize game entities
        self._ball = Ball(
            x=screen_width / 2,
            y=screen_height / 2,
            radius=ball_radius
        )
        
        self._paddle = Paddle(
            x=(screen_width - paddle_width) / 2,
            y=screen_height - 50,
            width=paddle_width,
            height=paddle_height
        )
        
        # Create bricks
        self._bricks: List[Brick] = []
        self._create_bricks(brick_rows, brick_cols, brick_width, brick_height)
        
        # Initialize score tracking
        self._score = Score()
        self._score.set_total_bricks(len(self._bricks))
        
        # Game state flags
        self._game_over = False
        self._win = False

    def _create_bricks(self, rows: int, cols: int, width: float, height: float) -> None:
        """
        Create a grid of bricks at the top of the screen.

        Args:
            rows (int): Number of rows of bricks.
            cols (int): Number of columns of bricks.
            width (float): Width of each brick.
            height (float): Height of each brick.
        """
        # Leave some space at the top for bricks
        start_y = 50
        # Calculate horizontal spacing to center the bricks
        total_width = cols * width
        start_x = (self._screen_width - total_width) / 2
        
        for row in range(rows):
            for col in range(cols):
                brick_x = start_x + col * width
                brick_y = start_y + row * height
                # Create brick with increasing points for rows
                points = (row + 1) * 10
                self._bricks.append(Brick(brick_x, brick_y, width, height, points))

    def _handle_collisions(self) -> None:
        """
        Handle all collisions in the game including ball-wall, ball-paddle, 
        and ball-brick collisions.
        """
        # Ball-wall collisions
        if self._ball.x - self._ball.radius <= 0 or self._ball.x + self._ball.radius >= self._screen_width:
            self._ball.bounce('horizontal')
            
        if self._ball.y - self._ball.radius <= 0:
            self._ball.bounce('vertical')
            
        # Ball-paddle collision
        paddle_rect = self._paddle.get_rect()
        ball_rect = (self._ball.x - self._ball.radius, 
                    self._ball.y - self._ball.radius, 
                    self._ball.radius * 2, 
                    self._ball.radius * 2)
        
        if check_collision(paddle_rect, ball_rect):
            self._ball.bounce('vertical')
            
        # Ball-brick collisions
        for brick in self._bricks:
            if not brick.is_destroyed:
                brick_rect = brick.get_rect()
                ball_rect = (self._ball.x - self._ball.radius, 
                            self._ball.y - self._ball.radius, 
                            self._ball.radius * 2, 
                            self._ball.radius * 2)
                
                if check_collision(brick_rect, ball_rect):
                    brick.destroy()
                    self._score.update(brick.points)
                    self._ball.bounce('vertical')
                    break  # Only handle one collision per frame to avoid issues

    def _check_game_state(self) -> None:
        """
        Check if the game has been won or lost.
        """
        # Check win condition
        if self._score.is_win():
            self._win = True
            self._game_over = True
            
        # Check loss condition (placeholder - could be ball falling below paddle)
        if self._score.is_loss():
            self._game_over = True

    def run(self) -> None:
        """
        Run the main game loop.
        
        This method controls the flow of the game, updating game entities
        and handling user input until the game ends.
        """
        # In a real implementation, this would contain the pygame event loop
        # and rendering code. For this exercise, we'll simulate a basic run.
        
        # Simulate game loop iterations
        for _ in range(100):  # Simulate 100 frames
            if self._game_over:
                break
                
            # Update ball position
            self._ball.move()
            
            # Handle collisions
            self._handle_collisions()
            
            # Check win/loss conditions
            self._check_game_state()
            
            # In a real implementation, this would include rendering
            # and input handling with pygame
            
        # Final game state
        if self._win:
            print("Congratulations! You won!")
        else:
            print("Game Over!")

    @property
    def ball(self) -> Ball:
        """Get the game's ball."""
        return self._ball

    @property
    def paddle(self) -> Paddle:
        """Get the game's paddle."""
        return self._paddle

    @property
    def bricks(self) -> List[Brick]:
        """Get the list of bricks in the game."""
        return self._bricks

    @property
    def score(self) -> Score:
        """Get the game's score tracker."""
        return self._score

    @property
    def game_over(self) -> bool:
        """Check if the game is over."""
        return self._game_over

    @property
    def win(self) -> bool:
        """Check if the player has won."""
        return self._win