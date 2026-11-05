"""
Game lifecycle orchestration for the Brick Breaker game.

This module coordinates the game's main loop, managing the ball, paddle,
bricks, and score while handling game states and events.
"""

from typing import List, Tuple
from .ball import Ball
from .paddle import Paddle
from .brick import Brick
from .collision import check_collision
from .score import Score


class Game:
    """
    Orchestrates the main game loop and manages game entities.
    
    This class handles the coordination of all game elements including
    the ball, paddle, bricks, and score tracking.
    """

    def __init__(self, screen_width: float = 800.0, screen_height: float = 600.0, 
                 paddle_speed: float = 8.0, ball_speed_x: float = 5.0, ball_speed_y: float = -5.0):
        """
        Initialize a new Game instance.
        
        Args:
            screen_width (float): Width of the game screen (default: 800.0).
            screen_height (float): Height of the game screen (default: 600.0).
            paddle_speed (float): Speed of the paddle (default: 8.0).
            ball_speed_x (float): Initial horizontal speed of the ball (default: 5.0).
            ball_speed_y (float): Initial vertical speed of the ball (default: -5.0).
        """
        self.screen_width = screen_width
        self.screen_height = screen_height
        
        # Initialize game entities
        self.ball = Ball(
            x=screen_width / 2,
            y=screen_height / 2,
            speed_x=ball_speed_x,
            speed_y=ball_speed_y
        )
        
        self.paddle = Paddle(
            x=screen_width / 2 - 40,
            y=screen_height - 30,
            speed=paddle_speed
        )
        
        # Create bricks (5 rows, 10 columns)
        self.bricks: List[Brick] = []
        brick_width = 75.0
        brick_height = 20.0
        brick_padding = 5.0
        start_x = (screen_width - (10 * (brick_width + brick_padding))) / 2
        start_y = 50.0
        
        for row in range(5):
            for col in range(10):
                x = start_x + col * (brick_width + brick_padding)
                y = start_y + row * (brick_height + brick_padding)
                brick = Brick(x, y, brick_width, brick_height)
                self.bricks.append(brick)
        
        # Initialize score tracking
        self.score = Score()
        self.score.set_total_bricks(len(self.bricks))
        
        # Game state
        self.lives = 3
        self.running = False

    def run(self) -> None:
        """
        Run the main game loop.
        
        This method initializes the game state and enters the main loop
        where game updates and rendering occur.
        """
        self.running = True
        while self.running:
            self._update()
            # In a full implementation, this would handle rendering
            # For now, we just process game logic
            
            # Check win condition
            if self.score.is_win():
                self.running = False
                break
                
            # Check loss condition
            if self.lives <= 0:
                self.running = False
                break

    def _update(self) -> None:
        """
        Update the game state for one frame.
        
        Handles ball movement, collision detection, and game logic updates.
        """
        # Move the ball
        self.ball.move()
        
        # Handle wall collisions
        if self.ball.x - self.ball.radius <= 0 or self.ball.x + self.ball.radius >= self.screen_width:
            self.ball.bounce('horizontal')
        if self.ball.y - self.ball.radius <= 0:
            self.ball.bounce('vertical')
            
        # Handle paddle collision
        ball_rect = self.ball.get_rect()
        paddle_rect = self.paddle.get_rect()
        if check_collision(ball_rect, paddle_rect):
            self.ball.bounce('vertical')
        
        # Handle brick collisions
        bricks_to_remove = []
        for brick in self.bricks:
            if not brick.destroyed:
                brick_rect = brick.get_rect()
                if check_collision(ball_rect, brick_rect):
                    brick.destroy()
                    self.score.update(brick.points)
                    self.ball.bounce('vertical')
                    bricks_to_remove.append(brick)
                    break  # Only handle one collision per frame
                    
        # Handle ball going below screen (lose a life)
        if self.ball.y > self.screen_height:
            self.lives -= 1
            # Reset ball position
            self.ball.x = self.screen_width / 2
            self.ball.y = self.screen_height / 2
            self.ball.speed_x = abs(self.ball.speed_x)  # Ensure it moves right
            self.ball.speed_y = -abs(self.ball.speed_y)  # Ensure it moves up