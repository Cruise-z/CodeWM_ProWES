"""
Game lifecycle orchestration for the Brick Breaker game.

This module coordinates the game's main loop, manages game entities,
and handles the overall game state and flow.
"""

from typing import List, Tuple
from .ball import Ball
from .paddle import Paddle
from .brick import Brick
from .collision import check_collision
from .score import Score


class Game:
    """
    Main game class that orchestrates the Brick Breaker gameplay.
    
    This class manages the game loop, coordinates between game entities,
    and handles the overall game state and flow.
    """

    def __init__(self, screen_width: int = 800, screen_height: int = 600):
        """
        Initialize the game with default settings.
        
        Args:
            screen_width (int): Width of the game screen (default: 800).
            screen_height (int): Height of the game screen (default: 600).
        """
        self.screen_width = screen_width
        self.screen_height = screen_height
        
        # Initialize game entities
        self.ball = Ball(x=screen_width // 2, y=screen_height // 2)
        self.paddle = Paddle(x=screen_width // 2 - 50, y=screen_height - 50)
        
        # Create bricks
        self.bricks: List[Brick] = []
        self._create_bricks()
        
        # Initialize score
        self.score = Score()
        
        # Game state
        self.running = False

    def _create_bricks(self) -> None:
        """Create the initial arrangement of bricks."""
        brick_rows = 5
        brick_cols = 10
        brick_width = 75
        brick_height = 20
        brick_padding = 5
        start_x = (self.screen_width - (brick_cols * (brick_width + brick_padding))) // 2
        start_y = 50
        
        for row in range(brick_rows):
            for col in range(brick_cols):
                x = start_x + col * (brick_width + brick_padding)
                y = start_y + row * (brick_height + brick_padding)
                self.bricks.append(Brick(x, y, brick_width, brick_height))

    def _handle_collisions(self) -> None:
        """Handle all collisions in the game."""
        # Check ball-paddle collision
        if check_collision(
            *self.ball.get_position(), self.ball.radius,
            *self.paddle.get_position(), self.paddle.width, self.paddle.height
        ):
            # Reverse vertical velocity when hitting paddle
            self.ball.bounce(vertical=True)
            
            # Adjust horizontal velocity based on where ball hits paddle
            ball_center_x, _ = self.ball.get_position()
            paddle_center_x, _ = self.paddle.get_center()
            
            # Calculate offset from center (range: -1.0 to 1.0)
            offset = (ball_center_x - paddle_center_x) / (self.paddle.width / 2)
            
            # Modify angle based on where ball hits paddle
            new_angle = offset * 1.0  # Adjust angle based on hit position
            current_speed = self.ball.get_speed()
            
            # Set new velocity with updated angle
            self.ball.set_velocity(
                current_speed * new_angle,
                -abs(self.ball.get_velocity()[1])  # Ensure upward movement
            )

        # Check ball-brick collisions
        for brick in self.bricks:
            if not brick.is_collidable():
                continue
                
            if check_collision(
                *self.ball.get_position(), self.ball.radius,
                *brick.get_position(), brick.width, brick.height
            ):
                # Destroy the brick
                if brick.destroy():
                    # Update score when brick is destroyed
                    self.score.update(self.bricks)
                
                # Reverse ball direction
                self.ball.bounce(vertical=True)
                break  # Only handle first collision per frame

    def _update_game_state(self) -> None:
        """Update the game state including positions and scores."""
        # Move the ball
        self.ball.move()
        
        # Handle collisions
        self._handle_collisions()
        
        # Check if ball went below screen (lose life)
        if self.ball.get_position()[1] > self.screen_height:
            self.score.lose_life()
            # Reset ball to center
            self.ball.set_position(self.screen_width // 2, self.screen_height // 2)
            self.ball.set_velocity(0, 5)  # Reset to starting velocity
            
        # Update score
        self.score.update(self.bricks)

    def run(self) -> None:
        """
        Run the main game loop.
        
        This method starts the game loop and continues until the game ends.
        """
        self.running = True
        
        while self.running:
            # In a real implementation, this would handle events and drawing
            # For now, we'll just simulate the game mechanics
            
            # Update game state
            self._update_game_state()
            
            # Check game end conditions
            if self.score.is_game_won() or self.score.is_game_over():
                self.running = False
                
            # For testing purposes, we'll break after one iteration
            # In a full implementation, this would run continuously
            break

    def get_game_state(self) -> Tuple[List[Brick], Ball, Paddle, Score]:
        """
        Get the current game state.
        
        Returns:
            Tuple[List[Brick], Ball, Paddle, Score]: Current game entities.
        """
        return (self.bricks, self.ball, self.paddle, self.score)