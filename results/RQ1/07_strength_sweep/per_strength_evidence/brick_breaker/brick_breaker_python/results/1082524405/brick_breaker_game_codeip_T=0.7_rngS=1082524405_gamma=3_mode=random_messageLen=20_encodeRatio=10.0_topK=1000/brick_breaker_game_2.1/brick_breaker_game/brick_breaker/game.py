"""Game orchestration module for the Brick Breaker game."""

import pygame
from typing import List, Optional
from .ball import Ball
from .paddle import Paddle
from .brick import Brick
from .collision import check_collision, handle_ball_paddle_collision, handle_ball_brick_collision
from .score import Score


class Game:
    """Orchestrates the game lifecycle, managing entities and game rules."""

    def __init__(self, screen_width: int = 800, screen_height: int = 600):
        """Initialize the game with default screen dimensions.
        
        Args:
            screen_width: Width of the game window (default: 800).
            screen_height: Height of the game window (default: 600).
        """
        self.screen_width = screen_width
        self.screen_height = screen_height
        self.ball: Optional[Ball] = None
        self.paddle: Optional[Paddle] = None
        self.bricks: List[Brick] = []
        self.score: Optional[Score] = None
        self.running = False
        self.ball_lost = False

    def setup_game(self) -> None:
        """Initialize game entities and state."""
        # Initialize Pygame
        pygame.init()
        
        # Create the game window
        self.screen = pygame.display.set_mode((self.screen_width, self.screen_height))
        pygame.display.set_caption("Brick Breaker")
        
        # Create game entities
        self.ball = Ball(
            x=self.screen_width // 2,
            y=self.screen_height // 2
        )
        
        self.paddle = Paddle(
            x=self.screen_width // 2 - 40,
            y=self.screen_height - 30
        )
        
        # Create bricks
        self.bricks = []
        brick_rows = 5
        brick_cols = 10
        brick_width = 75
        brick_height = 20
        brick_padding = 5
        brick_offset_x = 30
        brick_offset_y = 60
        
        for row in range(brick_rows):
            for col in range(brick_cols):
                x = brick_offset_x + col * (brick_width + brick_padding)
                y = brick_offset_y + row * (brick_height + brick_padding)
                # Alternate colors for visual appeal
                colors = [
                    (255, 0, 0),    # Red
                    (255, 165, 0),  # Orange
                    (255, 255, 0),  # Yellow
                    (0, 255, 0),    # Green
                    (0, 0, 255)     # Blue
                ]
                color = colors[row % len(colors)]
                self.bricks.append(Brick(x, y, brick_width, brick_height, color))
        
        # Initialize score
        self.score = Score()

    def run(self) -> None:
        """Run the main game loop."""
        self.setup_game()
        self.running = True
        
        clock = pygame.time.Clock()
        
        while self.running:
            # Handle events
            for event in pygame.event.get():
                if event.type == pygame.QUIT:
                    self.running = False
            
            # Update game state
            self.update()
            
            # Render the game
            self.render()
            
            # Control game speed
            clock.tick(60)
        
        pygame.quit()

    def update(self) -> None:
        """Update game state including positions and collisions."""
        if not self.ball or not self.paddle:
            return
            
        # Move the ball
        self.ball.move()
        
        # Check for collisions
        self.check_collisions()
        
        # Check if ball is lost
        if self.ball.rect.top > self.screen_height:
            self.ball_lost = True
        
        # Check win condition
        if self.score and self.score.is_win(
            sum(1 for brick in self.bricks if brick.is_destroyed()),
            len(self.bricks)
        ):
            self.running = False

    def check_collisions(self) -> None:
        """Check and handle all collisions in the game."""
        if not self.ball or not self.paddle or not self.score:
            return
            
        # Ball and paddle collision
        if check_collision(self.ball, self.paddle):
            handle_ball_paddle_collision(self.ball, self.paddle)
        
        # Ball and brick collisions
        for brick in self.bricks:
            if not brick.is_destroyed() and check_collision(self.ball, brick):
                handle_ball_brick_collision(self.ball, brick)
                self.score.update(10)
                break  # Only process one collision per frame

    def render(self) -> None:
        """Render the game state to the screen."""
        if not self.ball or not self.paddle:
            return
            
        # Fill the screen with black
        self.screen.fill((0, 0, 0))
        
        # Draw the ball
        pygame.draw.circle(
            self.screen,
            (255, 255, 255),
            self.ball.get_position(),
            self.ball.radius
        )
        
        # Draw the paddle
        pygame.draw.rect(
            self.screen,
            (255, 255, 255),
            self.paddle.rect
        )
        
        # Draw the bricks
        for brick in self.bricks:
            if not brick.is_destroyed():
                pygame.draw.rect(
                    self.screen,
                    brick.color,
                    brick.rect
                )
        
        # Update the display
        pygame.display.flip()