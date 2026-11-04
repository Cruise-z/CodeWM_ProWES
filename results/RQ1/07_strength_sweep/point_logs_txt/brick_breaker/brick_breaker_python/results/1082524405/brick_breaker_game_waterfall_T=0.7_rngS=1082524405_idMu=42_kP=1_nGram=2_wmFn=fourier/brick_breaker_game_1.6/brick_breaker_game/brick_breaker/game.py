"""
Game module for the Brick Breaker game.

This module defines the Game class which orchestrates the game lifecycle,
managing the ball, paddle, bricks, and score.
"""

from typing import List, Tuple
from .ball import Ball
from .paddle import Paddle
from .brick import Brick
from .collision import check_collision
from .score import Score


class Game:
    """
    Represents the main game class for Brick Breaker.

    This class manages the game loop, entities, and game state.
    """

    def __init__(self):
        """Initialize a new Game instance."""
        # Initialize game entities
        self.ball = Ball(400, 300)
        self.paddle = Paddle(360, 550)
        
        # Create bricks - 10 rows of 10 bricks
        self.bricks: List[Brick] = []
        brick_width = 60.0
        brick_height = 20.0
        brick_padding = 5.0
        start_x = 50.0
        start_y = 50.0
        
        for row in range(10):
            for col in range(10):
                x = start_x + col * (brick_width + brick_padding)
                y = start_y + row * (brick_height + brick_padding)
                self.bricks.append(Brick(x, y, brick_width, brick_height))
        
        # Initialize score
        self.score = Score()
        self.score.set_total_bricks(len(self.bricks))
        
        # Game state
        self.running = False

    def run(self) -> str:
        """
        Run the main game loop.

        Returns:
            str: A message indicating the game has completed.
        """
        self.running = True
        while self.running:
            # Handle events (placeholder for pygame event handling)
            # In a real implementation, this would process pygame events
            
            # Update game state
            self._update()
            
            # Check win/lose conditions
            if self.score.is_win():
                self.running = False
                return "Game completed - You Win!"
            elif self.score.is_loss():
                self.running = False
                return "Game completed - You Lose!"
        
        return "Game completed"

    def _update(self) -> None:
        """Update the game state for one frame."""
        # Move the ball
        self.ball.move()
        
        # Check wall collisions
        self._check_wall_collisions()
        
        # Check paddle collision
        self._check_paddle_collision()
        
        # Check brick collisions
        self._check_brick_collisions()
        
        # Check if ball is out of bounds (lose life)
        if self.ball.get_position()[1] > 600:  # Ball below screen
            self.score.decrease_lives()
            # Reset ball position
            self.ball.reset_position(400, 300)

    def _check_wall_collisions(self) -> None:
        """Check for collisions with game walls."""
        x, y = self.ball.get_position()
        dx, dy = self.ball.get_velocity()
        
        # Left and right walls
        if x - self.ball.radius <= 0 or x + self.ball.radius >= 800:
            self.ball.bounce(horizontal=True)
        
        # Top wall
        if y - self.ball.radius <= 0:
            self.ball.bounce(vertical=True)

    def _check_paddle_collision(self) -> None:
        """Check for collision with the paddle."""
        ball_x, ball_y = self.ball.get_position()
        ball_radius = self.ball.radius
        paddle_x, paddle_y = self.paddle.get_position()
        paddle_width, paddle_height = self.paddle.get_dimensions()
        
        if check_collision(
            ball_x, ball_y, ball_radius,
            paddle_x, paddle_y, paddle_width, paddle_height
        ):
            self.ball.bounce(vertical=True)
            # Add some angle based on where ball hits paddle
            paddle_center = paddle_x + paddle_width / 2
            hit_pos = (ball_x - paddle_center) / (paddle_width / 2)
            self.ball.set_velocity(
                self.ball.speed * hit_pos,
                -abs(self.ball.dy)
            )

    def _check_brick_collisions(self) -> None:
        """Check for collisions with bricks."""
        ball_x, ball_y = self.ball.get_position()
        ball_radius = self.ball.radius
        
        for brick in self.bricks:
            if brick.is_destroyed():
                continue
                
            brick_x, brick_y = brick.get_position()
            brick_width, brick_height = brick.get_dimensions()
            
            if check_collision(
                ball_x, ball_y, ball_radius,
                brick_x, brick_y, brick_width, brick_height
            ):
                brick.destroy()
                self.score.increment_bricks_destroyed()
                self.score.update()
                
                # Determine bounce direction
                ball_center_x, ball_center_y = ball_x, ball_y
                brick_center_x = brick_x + brick_width / 2
                brick_center_y = brick_y + brick_height / 2
                
                # Simple bounce logic - bounce in direction of greater overlap
                dx = ball_center_x - brick_center_x
                dy = ball_center_y - brick_center_y
                
                if abs(dx) > abs(dy):
                    self.ball.bounce(horizontal=True)
                else:
                    self.ball.bounce(vertical=True)
                break  # Only one collision per frame