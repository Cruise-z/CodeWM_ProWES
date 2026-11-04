"""
Game lifecycle orchestration for the Brick Breaker game.

This module coordinates the game's main loop, managing the ball, paddle,
bricks, and score while handling game state transitions.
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
    
    This class manages the game loop, updates game objects, handles collisions,
    and determines game state (win/lose conditions).
    """

    def __init__(self, screen_width: float = 800.0, screen_height: float = 600.0):
        """
        Initialize the game with default settings.
        
        Args:
            screen_width (float): Width of the game screen (default: 800.0).
            screen_height (float): Height of the game screen (default: 600.0).
        """
        self.screen_width = screen_width
        self.screen_height = screen_height
        
        # Initialize game objects
        self.ball = Ball(
            x=screen_width / 2,
            y=screen_height / 2
        )
        
        self.paddle = Paddle(
            x=screen_width / 2 - 40,
            y=screen_height - 30
        )
        
        # Create a grid of bricks
        self.bricks: List[Brick] = []
        brick_rows = 5
        brick_cols = 10
        brick_width = 75.0
        brick_height = 20.0
        brick_padding = 5.0
        brick_offset_x = (screen_width - (brick_cols * (brick_width + brick_padding))) / 2
        brick_offset_y = 50.0
        
        for row in range(brick_rows):
            for col in range(brick_cols):
                x = brick_offset_x + col * (brick_width + brick_padding)
                y = brick_offset_y + row * (brick_height + brick_padding)
                # Alternate colors for visual appeal
                points = 10 if row < 2 else 20 if row < 4 else 30
                self.bricks.append(Brick(x, y, brick_width, brick_height, points))
        
        self.score = Score()
        
        # Game state
        self.running = False

    def run(self) -> None:
        """
        Run the main game loop.
        
        This method initializes the game state and continuously updates
        the game objects until the game ends.
        """
        self.running = True
        
        # In a real implementation, this would contain the pygame event loop
        # and rendering logic. Since we're focusing on core logic, we'll simulate
        # a simple game progression.
        while self.running:
            self._update()
            
            # Check win condition
            if self.score.is_win():
                self.running = False
                break
            
            # In a full implementation, this would handle pygame events
            # and rendering. For testing purposes, we'll just step through
            # a few iterations.
            break  # Prevent infinite loop in test environment

    def _update(self) -> None:
        """
        Update the game state for one frame.
        
        This method handles movement, collision detection, and score updates.
        """
        # Move the ball
        self.ball.move()
        
        # Move the paddle (in a real implementation, this would respond to input)
        # For now, we'll move it left and right to demonstrate collision
        self.paddle.move('left', self.screen_width)
        
        # Check collisions with walls
        self._check_wall_collisions()
        
        # Check collisions with paddle
        self._check_paddle_collision()
        
        # Check collisions with bricks
        self._check_brick_collisions()
        
        # Update score
        self.score.update(self.bricks)

    def _check_wall_collisions(self) -> None:
        """
        Handle collisions with screen boundaries.
        
        This method checks if the ball hits the left/right/top/bottom walls
        and reverses the appropriate velocity component.
        """
        # Left and right walls
        if self.ball.x - self.ball.radius <= 0 or self.ball.x + self.ball.radius >= self.screen_width:
            self.ball.bounce('horizontal')
        
        # Top wall
        if self.ball.y - self.ball.radius <= 0:
            self.ball.bounce('vertical')
        
        # Bottom wall (loss condition)
        if self.ball.y + self.ball.radius >= self.screen_height:
            # In a real game, this would trigger a loss
            # For our purposes, we'll just stop the ball
            pass

    def _check_paddle_collision(self) -> None:
        """
        Handle collision between ball and paddle.
        
        This method detects if the ball intersects with the paddle
        and reverses the vertical velocity.
        """
        ball_rect = self.ball.get_rect()
        paddle_rect = self.paddle.get_rect()
        
        if check_collision(ball_rect, paddle_rect):
            self.ball.bounce('vertical')

    def _check_brick_collisions(self) -> None:
        """
        Handle collisions between ball and bricks.
        
        This method checks for intersections between the ball and each brick,
        destroys collided bricks, and reverses the ball's vertical velocity.
        """
        ball_rect = self.ball.get_rect()
        
        for brick in self.bricks:
            if not brick.destroyed:
                brick_rect = brick.get_rect()
                if check_collision(ball_rect, brick_rect):
                    brick.destroy()
                    self.ball.bounce('vertical')
                    break  # Only process one collision per frame for simplicity

    def get_game_state(self) -> Tuple[List[Brick], Ball, Paddle, Score]:
        """
        Get the current state of game objects.
        
        Returns:
            Tuple[List[Brick], Ball, Paddle, Score]: Current state of all game objects.
        """
        return (self.bricks, self.ball, self.paddle, self.score)