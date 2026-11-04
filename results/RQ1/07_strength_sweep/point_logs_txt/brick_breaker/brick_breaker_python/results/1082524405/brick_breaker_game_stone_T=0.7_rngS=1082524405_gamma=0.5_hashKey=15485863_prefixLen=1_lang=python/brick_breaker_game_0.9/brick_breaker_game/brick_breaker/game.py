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
    Main game controller that orchestrates the Brick Breaker gameplay.
    
    This class manages the game loop, updates game objects, handles
    collisions, and tracks the game state including scoring and win/loss
    conditions.
    """

    def __init__(self, width: float = 800.0, height: float = 600.0):
        """
        Initialize the game with default dimensions and entities.
        
        Args:
            width (float): Game window width, defaults to 800.0
            height (float): Game window height, defaults to 600.0
        """
        self.width = width
        self.height = height
        
        # Initialize game objects
        self.ball = Ball(x=width / 2, y=height / 2)
        self.paddle = Paddle(x=width / 2 - 40, y=height - 30)
        
        # Create bricks in a grid pattern
        self.bricks: List[Brick] = []
        brick_width = 75.0
        brick_height = 20.0
        brick_padding = 5.0
        rows = 5
        cols = 10
        
        for row in range(rows):
            for col in range(cols):
                x = col * (brick_width + brick_padding) + brick_padding
                y = row * (brick_height + brick_padding) + brick_padding + 50
                self.bricks.append(Brick(x, y, brick_width, brick_height))
        
        # Initialize score tracking
        self.score = Score()
        
        # Game state
        self.running = False
        self.game_over = False
        self.win = False
        
    def run(self) -> None:
        """
        Run the main game loop.
        
        This method initializes the game state and executes the main loop
        until the game ends. It handles updates, collision detection,
        and rendering (though rendering is abstracted away in this implementation).
        """
        self.running = True
        self.game_over = False
        self.win = False
        
        # Set initial ball velocity
        self.ball.dx = 3.0
        self.ball.dy = -3.0
        
        # Main game loop
        while self.running and not self.game_over:
            self._update()
            
            # Check win condition
            if self.score.is_win(len(self.bricks)):
                self.win = True
                self.running = False
                
        # End game processing
        if self.win:
            print("Congratulations! You won!")
        else:
            print("Game Over!")
            
    def _update(self) -> None:
        """
        Update game state for one frame.
        
        This private method handles movement, collision detection,
        and game logic updates for a single frame.
        """
        # Move the ball
        self.ball.move()
        
        # Move the paddle (in a real implementation, this would be controlled by input)
        # For simplicity, we'll just move it horizontally back and forth
        self.paddle.move(1)  # Move right
        self.paddle.constrain_to_bounds(0, self.width, 0, self.height)
        
        # Check wall collisions
        self._handle_wall_collisions()
        
        # Check paddle collision
        self._handle_paddle_collision()
        
        # Check brick collisions
        self._handle_brick_collisions()
        
        # Update score
        self.score.update(self.bricks)
        
    def _handle_wall_collisions(self) -> None:
        """
        Handle collisions with game boundaries (walls).
        
        This method checks if the ball hits the left/right/top/bottom walls
        and reverses the appropriate velocity component.
        """
        # Left and right walls
        if self.ball.x - self.ball.radius <= 0 or self.ball.x + self.ball.radius >= self.width:
            self.ball.bounce(horizontal=True)
            
        # Top wall
        if self.ball.y - self.ball.radius <= 0:
            self.ball.bounce(vertical=True)
            
        # Bottom wall - lose condition
        if self.ball.y + self.ball.radius >= self.height:
            self.running = False
            
    def _handle_paddle_collision(self) -> None:
        """
        Handle collision between the ball and the paddle.
        
        This method detects if the ball collides with the paddle and
        responds by bouncing the ball appropriately.
        """
        ball_rect = self.ball.get_rect()
        paddle_rect = self.paddle.get_rect()
        
        if check_collision(ball_rect, paddle_rect):
            # Calculate bounce angle based on where the ball hits the paddle
            # Simple vertical bounce for now
            self.ball.bounce(vertical=True)
            
    def _handle_brick_collisions(self) -> None:
        """
        Handle collisions between the ball and bricks.
        
        This method iterates through all bricks, checks for collisions,
        destroys hit bricks, and bounces the ball accordingly.
        """
        ball_rect = self.ball.get_rect()
        
        for brick in self.bricks:
            if not brick.is_destroyed():
                brick_rect = brick.get_rect()
                
                if check_collision(ball_rect, brick_rect):
                    # Destroy the brick
                    brick.destroy()
                    
                    # Bounce the ball (simple bounce)
                    self.ball.bounce(vertical=True)
                    
                    # Break after first collision to prevent multiple bricks from affecting the ball
                    break
                    
    def reset_game(self) -> None:
        """
        Reset the game to its initial state.
        
        This method resets all game objects to their starting positions
        and clears the score.
        """
        # Reset ball position and velocity
        self.ball.reset_position(self.width / 2, self.height / 2)
        self.ball.dx = 3.0
        self.ball.dy = -3.0
        
        # Reset paddle position
        self.paddle.set_position(self.width / 2 - 40, self.height - 30)
        
        # Reset bricks
        for brick in self.bricks:
            brick.destroyed = False
            
        # Reset score
        self.score = Score()
        
        # Reset game state
        self.running = False
        self.game_over = False
        self.win = False