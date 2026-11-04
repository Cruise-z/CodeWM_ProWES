"""
Game lifecycle orchestration for the Brick Breaker game.

This module coordinates the game's main loop, entity updates,
and collision handling to create a complete gameplay experience.
"""

import pygame
from typing import List, Tuple
from .ball import Ball
from .paddle import Paddle
from .brick import Brick
from .collision import check_collision, handle_ball_paddle_collision, handle_ball_brick_collision
from .score import Score


class Game:
    """
    Main game controller that orchestrates all game entities and logic.
    
    This class manages the game state, updates all entities, handles
    collisions, and controls the main game loop.
    """

    def __init__(self, screen_width: int = 800, screen_height: int = 600) -> None:
        """
        Initialize the game with default settings.
        
        Args:
            screen_width: Width of the game screen (default: 800)
            screen_height: Height of the game screen (default: 600)
        """
        # Screen dimensions
        self.screen_width = screen_width
        self.screen_height = screen_height
        
        # Initialize game entities
        self.ball = Ball(
            x=screen_width // 2,
            y=screen_height // 2
        )
        
        self.paddle = Paddle(
            x=screen_width // 2,
            y=screen_height - 50
        )
        
        # Create bricks in a grid pattern
        self.bricks: List[Brick] = []
        self._create_bricks()
        
        # Initialize score tracking
        self.score = Score()
        
        # Game state
        self.running = False

    def _create_bricks(self) -> None:
        """Create a grid of bricks at the top of the screen."""
        brick_width = 75
        brick_height = 20
        brick_padding = 5
        rows = 5
        cols = 10
        
        start_x = (self.screen_width - (cols * (brick_width + brick_padding) - brick_padding)) // 2
        start_y = 50
        
        colors = [
            (255, 0, 0),    # Red
            (255, 165, 0),  # Orange
            (255, 255, 0),  # Yellow
            (0, 255, 0),    # Green
            (0, 0, 255)     # Blue
        ]
        
        for row in range(rows):
            color = colors[row % len(colors)]
            for col in range(cols):
                x = start_x + col * (brick_width + brick_padding)
                y = start_y + row * (brick_height + brick_padding)
                self.bricks.append(Brick(x, y, brick_width, brick_height, color))

    def _handle_events(self) -> None:
        """Handle pygame events such as quitting and keyboard input."""
        for event in pygame.event.get():
            if event.type == pygame.QUIT:
                self.running = False

    def _handle_input(self) -> None:
        """Process keyboard input for paddle movement."""
        keys = pygame.key.get_pressed()
        if keys[pygame.K_LEFT]:
            self.paddle.move('left', self.screen_width)
        if keys[pygame.K_RIGHT]:
            self.paddle.move('right', self.screen_width)

    def _update_entities(self) -> None:
        """Update all game entities and handle collisions."""
        # Move the ball
        self.ball.move()
        
        # Handle wall collisions
        if self.ball.x - self.ball.radius <= 0 or self.ball.x + self.ball.radius >= self.screen_width:
            self.ball.bounce('horizontal')
        if self.ball.y - self.ball.radius <= 0:
            self.ball.bounce('vertical')
            
        # Handle paddle collision
        if check_collision(self.ball, self.paddle):
            handle_ball_paddle_collision(self.ball, self.paddle)
            
        # Handle brick collisions
        for brick in self.bricks:
            if not brick.destroyed and check_collision(self.ball, brick):
                handle_ball_brick_collision(self.ball, brick)
                brick.destroy()
                break  # Only process one collision per frame
                
        # Check if ball is lost (fell below screen)
        if self.ball.y > self.screen_height:
            self.score.lose_life()
            # Reset ball position
            self.ball.x = self.screen_width // 2
            self.ball.y = self.screen_height // 2
            self.ball.speed_x = 5.0
            self.ball.speed_y = -5.0
            
        # Update score based on destroyed bricks
        self.score.update(self.bricks)

    def run(self) -> None:
        """
        Run the main game loop.
        
        This method initializes pygame, runs the game loop until the
        game is over, and then cleans up resources.
        """
        pygame.init()
        screen = pygame.display.set_mode((self.screen_width, self.screen_height))
        pygame.display.set_caption("Brick Breaker")
        clock = pygame.time.Clock()
        
        self.running = True
        
        while self.running and not self.score.is_game_over() and not self.score.is_win():
            self._handle_events()
            self._handle_input()
            self._update_entities()
            
            # Drawing code would go here in a full implementation
            # For now, we just update the game state
            
            clock.tick(60)  # Cap at 60 FPS
            
        pygame.quit()