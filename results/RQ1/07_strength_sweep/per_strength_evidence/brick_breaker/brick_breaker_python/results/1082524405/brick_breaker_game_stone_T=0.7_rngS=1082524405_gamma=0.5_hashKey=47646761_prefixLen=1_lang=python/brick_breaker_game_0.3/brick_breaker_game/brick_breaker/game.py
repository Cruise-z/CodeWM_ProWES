"""
Game orchestration module for the Brick Breaker game.

This module coordinates the game lifecycle, managing the ball, paddle,
bricks, and score while handling the main game loop and state transitions.
"""

from typing import List, Tuple
from .ball import Ball
from .paddle import Paddle
from .brick import Brick
from .collision import check_collision, check_paddle_collision, check_wall_collision
from .score import Score


class Game:
    """
    Main game class that orchestrates the Brick Breaker gameplay.
    
    This class manages the game state, updates game entities, and handles
    the game loop and win/lose conditions.
    """
    
    def __init__(self, screen_width: float = 800.0, screen_height: float = 600.0, 
                 paddle_width: float = 100.0, paddle_height: float = 15.0,
                 ball_radius: float = 10.0, brick_width: float = 75.0, brick_height: float = 20.0):
        """
        Initialize the game with default parameters.
        
        Args:
            screen_width: Width of the game screen
            screen_height: Height of the game screen
            paddle_width: Width of the paddle
            paddle_height: Height of the paddle
            ball_radius: Radius of the ball
            brick_width: Width of each brick
            brick_height: Height of each brick
        """
        self.screen_width = screen_width
        self.screen_height = screen_height
        self.paddle_width = paddle_width
        self.paddle_height = paddle_height
        self.ball_radius = ball_radius
        self.brick_width = brick_width
        self.brick_height = brick_height
        
        # Initialize game entities
        self.ball = Ball(
            x=screen_width / 2,
            y=screen_height / 2,
            radius=ball_radius
        )
        
        self.paddle = Paddle(
            x=(screen_width - paddle_width) / 2,
            y=screen_height - 50,
            width=paddle_width,
            height=paddle_height
        )
        
        # Create bricks in a grid pattern
        self.bricks: List[Brick] = []
        self._create_bricks()
        
        # Initialize score
        self.score = Score()
        
        # Game state
        self.lives = 3
        self.game_over = False
        self.won = False

    def _create_bricks(self) -> None:
        """Create a grid of bricks at the top of the screen."""
        rows = 5
        cols = 10
        padding = 5
        offset_x = 50
        offset_y = 50
        
        for row in range(rows):
            for col in range(cols):
                x = offset_x + col * (self.brick_width + padding)
                y = offset_y + row * (self.brick_height + padding)
                # Alternate colors for visual appeal (not implemented here)
                brick = Brick(x, y, self.brick_width, self.brick_height)
                self.bricks.append(brick)

    def _handle_collisions(self) -> None:
        """Handle all collision detections and responses."""
        # Check wall collisions
        hit_lr, hit_tb = check_wall_collision(
            self.ball.x, self.ball.y, self.ball_radius,
            self.screen_width, self.screen_height
        )
        
        # Handle wall bounces
        if hit_lr:
            self.ball.bounce('horizontal')
        if hit_tb:
            self.ball.bounce('vertical')
            
        # Check paddle collision
        paddle_bounds = self.paddle.get_bounds()
        if check_paddle_collision(
            self.ball.x, self.ball.y, self.ball_radius,
            paddle_bounds[0], paddle_bounds[1], paddle_bounds[2], paddle_bounds[3]
        ):
            self.ball.bounce('vertical')
            
        # Check brick collisions
        for brick in self.bricks:
            if not brick.is_destroyed():
                brick_bounds = brick.get_bounds()
                if check_collision(
                    self.ball.x, self.ball.y, self.ball_radius,
                    brick_bounds[0], brick_bounds[1], brick_bounds[2], brick_bounds[3]
                ):
                    brick.destroy()
                    self.score.update(brick.points)
                    self.ball.bounce('vertical')
                    break  # Only handle one collision per frame

    def _update_game_state(self) -> None:
        """Update game state including checking win/lose conditions."""
        # Check if ball is out of bounds (player loses a life)
        if self.ball.y > self.screen_height:
            self.lives -= 1
            if self.lives <= 0:
                self.game_over = True
            else:
                # Reset ball position
                self.ball.x = self.screen_width / 2
                self.ball.y = self.screen_height / 2
                self.ball.speed_x = 5.0
                self.ball.speed_y = 5.0
                
        # Check win condition
        destroyed_bricks = sum(1 for brick in self.bricks if brick.is_destroyed())
        if self.score.is_win(len(self.bricks), destroyed_bricks):
            self.won = True
            self.game_over = True

    def run(self) -> None:
        """
        Run the main game loop.
        
        This method continuously updates the game state and handles
        input until the game ends.
        """
        # Simple game loop - in a real implementation this would integrate with pygame
        while not self.game_over:
            # Update ball position
            self.ball.move()
            
            # Handle collisions
            self._handle_collisions()
            
            # Update game state
            self._update_game_state()
            
            # In a real implementation, we would process events, render graphics,
            # and control frame rate here
            
        # Game ended - display results
        if self.won:
            print("Congratulations! You won!")
        else:
            print("Game Over! Better luck next time!")

    def get_game_state(self) -> Tuple[int, int, int, bool, bool]:
        """
        Get the current game state.
        
        Returns:
            Tuple of (score, lives, destroyed_bricks, game_over, won)
        """
        destroyed_bricks = sum(1 for brick in self.bricks if brick.is_destroyed())
        return (
            self.score.get_score(),
            self.lives,
            destroyed_bricks,
            self.game_over,
            self.won
        )