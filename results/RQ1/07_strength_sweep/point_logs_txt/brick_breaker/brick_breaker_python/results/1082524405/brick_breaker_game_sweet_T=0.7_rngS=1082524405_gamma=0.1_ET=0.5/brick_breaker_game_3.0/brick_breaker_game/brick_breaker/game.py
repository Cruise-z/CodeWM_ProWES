"""
Game lifecycle orchestration for the Brick Breaker game.

This module manages the main game loop, initializes game entities,
and coordinates the interaction between different game components.
"""

import pygame
from typing import List, Optional
from .ball import Ball
from .paddle import Paddle
from .brick import Brick
from .collision import check_collision, handle_ball_paddle_collision, handle_ball_brick_collision
from .score import Score


class Game:
    """
    Main game class that orchestrates the Brick Breaker gameplay.
    
    This class manages the game state, initializes all entities,
    runs the main game loop, and handles game events.
    """

    def __init__(self, screen_width: int = 800, screen_height: int = 600) -> None:
        """
        Initialize the game with default screen dimensions.
        
        Args:
            screen_width: Width of the game screen (default: 800)
            screen_height: Height of the game screen (default: 600)
        """
        # Initialize Pygame
        pygame.init()
        
        # Set up the display
        self.screen_width = screen_width
        self.screen_height = screen_height
        self.screen = pygame.display.set_mode((screen_width, screen_height))
        pygame.display.set_caption("Brick Breaker")
        
        # Clock for controlling frame rate
        self.clock = pygame.time.Clock()
        
        # Game entities
        self.ball: Optional[Ball] = None
        self.paddle: Optional[Paddle] = None
        self.bricks: List[Brick] = []
        self.score: Optional[Score] = None
        
        # Game state
        self.running = False
        
        # Initialize game entities
        self._initialize_entities()

    def _initialize_entities(self) -> None:
        """Initialize all game entities with default positions and properties."""
        # Create the ball
        self.ball = Ball(
            x=self.screen_width // 2,
            y=self.screen_height // 2,
            radius=10,
            speed_x=5.0,
            speed_y=-5.0
        )
        
        # Create the paddle
        paddle_x = (self.screen_width - 80) // 2
        self.paddle = Paddle(
            x=paddle_x,
            y=self.screen_height - 30,
            width=80,
            height=10,
            speed=8.0
        )
        
        # Create bricks
        self.bricks = []
        brick_rows = 5
        brick_cols = 10
        brick_width = 75
        brick_height = 20
        brick_padding = 5
        brick_offset_x = (self.screen_width - (brick_cols * (brick_width + brick_padding))) // 2
        brick_offset_y = 50
        
        colors = [
            (255, 0, 0),   # Red
            (255, 165, 0), # Orange
            (255, 255, 0), # Yellow
            (0, 255, 0),   # Green
            (0, 0, 255)    # Blue
        ]
        
        for row in range(brick_rows):
            for col in range(brick_cols):
                x = brick_offset_x + col * (brick_width + brick_padding)
                y = brick_offset_y + row * (brick_height + brick_padding)
                color = colors[row % len(colors)]
                self.bricks.append(Brick(x, y, brick_width, brick_height, color))
        
        # Create score tracker
        self.score = Score(0)

    def _handle_events(self) -> None:
        """Process game events such as keyboard input and window closing."""
        for event in pygame.event.get():
            if event.type == pygame.QUIT:
                self.running = False

    def _update_game_state(self) -> None:
        """Update the game state including ball movement and collision detection."""
        if not self.ball or not self.paddle or not self.score:
            return
            
        # Move the ball
        self.ball.move()
        
        # Handle wall collisions
        if self.ball.rect.left <= 0 or self.ball.rect.right >= self.screen_width:
            self.ball.bounce('horizontal')
        if self.ball.rect.top <= 0:
            self.ball.bounce('vertical')
            
        # Handle paddle collision
        if check_collision(self.ball, self.paddle):
            bounce_direction = handle_ball_paddle_collision(self.ball, self.paddle)
            self.ball.bounce(bounce_direction)
            
        # Handle brick collisions
        bricks_to_destroy = []
        for brick in self.bricks:
            if brick.active and check_collision(self.ball, brick):
                bounce_direction = handle_ball_brick_collision(self.ball, brick)
                self.ball.bounce(bounce_direction)
                bricks_to_destroy.append(brick)
                
        # Destroy collided bricks and update score
        for brick in bricks_to_destroy:
            brick.destroy()
            self.score.update(10, sum(1 for b in self.bricks if b.active), 3)  # Dummy balls remaining
            
        # Check if ball is out of bounds (lose condition)
        if self.ball.rect.top > self.screen_height:
            # Reset ball position for now (simplified)
            self.ball.rect.x = self.screen_width // 2
            self.ball.rect.y = self.screen_height // 2
            self.ball.speed_x = 5.0
            self.ball.speed_y = -5.0
            
        # Move paddle based on input
        keys = pygame.key.get_pressed()
        if keys[pygame.K_LEFT]:
            self.paddle.move('left', self.screen_width)
        if keys[pygame.K_RIGHT]:
            self.paddle.move('right', self.screen_width)

    def _draw_entities(self) -> None:
        """Render all game entities on the screen."""
        # Fill the screen with black background
        self.screen.fill((0, 0, 0))
        
        # Draw the ball
        if self.ball:
            pygame.draw.circle(
                self.screen,
                (255, 255, 255),
                (self.ball.rect.centerx, self.ball.rect.centery),
                self.ball.radius
            )
            
        # Draw the paddle
        if self.paddle:
            pygame.draw.rect(
                self.screen,
                (255, 255, 255),
                self.paddle.rect
            )
            
        # Draw the bricks
        for brick in self.bricks:
            if brick.active:
                pygame.draw.rect(
                    self.screen,
                    brick.color,
                    brick.rect
                )
                
        # Draw the score
        font = pygame.font.Font(None, 36)
        score_text = font.render(f"Score: {self.score.value if self.score else 0}", True, (255, 255, 255))
        self.screen.blit(score_text, (10, 10))
        
        # Update the display
        pygame.display.flip()

    def run(self) -> None:
        """
        Run the main game loop.
        
        This method controls the game execution flow, handling events,
        updating game state, and rendering the display.
        """
        self.running = True
        
        while self.running:
            # Handle events
            self._handle_events()
            
            # Update game state
            self._update_game_state()
            
            # Draw everything
            self._draw_entities()
            
            # Control the frame rate
            self.clock.tick(60)
            
        # Quit Pygame when the game loop ends
        pygame.quit()