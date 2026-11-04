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
    
    This class manages the game loop, updates game objects, handles
    collisions, and determines game state (win/lose).
    """

    def __init__(self, width: int = 800, height: int = 600):
        """
        Initialize the game with default dimensions and objects.
        
        Args:
            width (int): Game window width in pixels, defaults to 800
            height (int): Game window height in pixels, defaults to 600
        """
        self.width = width
        self.height = height
        
        # Initialize game objects
        self.ball = Ball(x=width / 2, y=height / 2)
        self.paddle = Paddle(x=width / 2 - 40, y=height - 30)
        self.bricks: List[Brick] = []
        self.score = Score()
        
        # Setup initial bricks
        self._setup_bricks()
        
        # Game state flags
        self.running = False
        self.won = False
        self.lost = False
        
    def _setup_bricks(self) -> None:
        """
        Create and position the initial set of bricks.
        
        This method creates a grid of bricks at the top of the screen
        with appropriate spacing and positioning.
        """
        brick_width = 75.0
        brick_height = 20.0
        brick_padding = 5.0
        rows = 5
        cols = 10
        
        # Calculate starting position to center the brick wall
        total_width = cols * (brick_width + brick_padding) - brick_padding
        start_x = (self.width - total_width) / 2
        start_y = 50.0
        
        # Create bricks in a grid pattern
        for row in range(rows):
            for col in range(cols):
                x = start_x + col * (brick_width + brick_padding)
                y = start_y + row * (brick_height + brick_padding)
                self.bricks.append(Brick(x, y, brick_width, brick_height))
                
    def _handle_collisions(self) -> None:
        """
        Handle all collision detections and responses in the game.
        
        This method checks for collisions between the ball and various
        game objects (paddle, bricks, walls) and responds appropriately.
        """
        # Get ball's bounding rectangle for collision detection
        ball_rect = self.ball.get_rect()
        
        # Check collision with paddle
        paddle_rect = self.paddle.get_rect()
        if check_collision(ball_rect, paddle_rect):
            # Bounce vertically when hitting paddle
            self.ball.bounce(vertical=True)
            
        # Check collision with bricks
        for brick in self.bricks:
            if not brick.is_destroyed():
                brick_rect = brick.get_rect()
                if check_collision(ball_rect, brick_rect):
                    brick.destroy()
                    self.ball.bounce(vertical=True)
                    break  # Only process one collision per frame
                    
        # Check collision with walls (left/right)
        if self.ball.x - self.ball.radius <= 0 or self.ball.x + self.ball.radius >= self.width:
            self.ball.bounce(horizontal=True)
            
        # Check collision with ceiling
        if self.ball.y - self.ball.radius <= 0:
            self.ball.bounce(vertical=True)
            
        # Check if ball falls below paddle (loss condition)
        if self.ball.y > self.height:
            self.lost = True
            
    def _update_game_state(self) -> None:
        """
        Update game state including score and win/loss conditions.
        
        This method updates the score based on destroyed bricks and
        checks if the player has won or lost the game.
        """
        # Update score based on destroyed bricks
        self.score.update(self.bricks)
        
        # Check win condition
        if self.score.is_win(len(self.bricks)):
            self.won = True
            
        # Check loss condition (already handled in _handle_collisions)
        
    def _reset_ball_position(self) -> None:
        """
        Reset the ball to the center of the screen.
        
        This method resets the ball's position and velocity to their
        initial states, typically called when the ball is lost.
        """
        self.ball.reset_position(self.width / 2, self.height / 2)
        self.ball.dx = 3.0  # Set initial horizontal velocity
        self.ball.dy = -3.0  # Set initial vertical velocity
        
    def run(self) -> str:
        """
        Run the main game loop.
        
        This method initializes the game state, runs the game loop,
        and handles game state transitions until the game ends.
        
        Returns:
            str: A message indicating the game result ("won" or "lost")
        """
        self.running = True
        self.won = False
        self.lost = False
        
        # Set initial ball velocity
        self.ball.dx = 3.0
        self.ball.dy = -3.0
        
        # Main game loop
        while self.running and not self.won and not self.lost:
            # Handle collisions
            self._handle_collisions()
            
            # Update game state
            self._update_game_state()
            
            # Move ball
            self.ball.move()
            
            # Move paddle (in a real implementation, this would be controlled by input)
            # For now, we'll just keep the paddle in place
            self.paddle.set_position(self.width / 2 - 40, self.height - 30)
            
            # Constrain paddle to bounds
            self.paddle.constrain_to_bounds(0, self.width, 0, self.height)
            
            # Check if ball is lost (falls below paddle)
            if self.ball.y > self.height:
                self.lost = True
                
        # Return result
        if self.won:
            return "won"
        elif self.lost:
            return "lost"
        else:
            return "ended"