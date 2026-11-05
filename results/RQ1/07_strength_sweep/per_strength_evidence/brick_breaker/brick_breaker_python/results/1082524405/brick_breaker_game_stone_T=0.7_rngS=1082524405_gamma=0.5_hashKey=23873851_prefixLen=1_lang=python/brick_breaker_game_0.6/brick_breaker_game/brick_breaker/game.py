"""
Game lifecycle orchestration for the Brick Breaker game.

This module coordinates the game's main loop, manages game entities,
and handles the overall game state and flow.
"""

import pygame
from typing import List, Optional
from .ball import Ball
from .paddle import Paddle
from .brick import Brick
from .collision import check_collision
from .score import Score


class Game:
    """
    Main game class that orchestrates the Brick Breaker game lifecycle.
    
    This class manages the game entities (ball, paddle, bricks),
    handles game logic (collision detection, scoring), and controls
    the main game loop.
    """

    def __init__(self, screen_width: int = 800, screen_height: int = 600):
        """
        Initialize the game with default settings.
        
        Args:
            screen_width: Width of the game screen (default: 800)
            screen_height: Height of the game screen (default: 600)
        """
        # Initialize Pygame
        pygame.init()
        
        # Screen setup
        self.screen_width = screen_width
        self.screen_height = screen_height
        self.screen = pygame.display.set_mode((screen_width, screen_height))
        pygame.display.set_caption("Brick Breaker")
        
        # Game entities
        self.ball: Optional[Ball] = None
        self.paddle: Optional[Paddle] = None
        self.bricks: List[Brick] = []
        self.score: Optional[Score] = None
        
        # Game state
        self.running = False
        self.clock = pygame.time.Clock()
        
        # Initialize game objects
        self._initialize_game_objects()

    def _initialize_game_objects(self) -> None:
        """Initialize all game objects with default positions and properties."""
        # Create ball
        self.ball = Ball(
            x=self.screen_width // 2,
            y=self.screen_height // 2,
            radius=10,
            speed_x=5.0,
            speed_y=-5.0
        )
        
        # Create paddle
        self.paddle = Paddle(
            x=self.screen_width // 2,
            y=self.screen_height - 50,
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
        
        colors = [(255, 0, 0), (255, 165, 0), (255, 255, 0), (0, 255, 0), (0, 0, 255)]
        
        for row in range(brick_rows):
            for col in range(brick_cols):
                x = brick_offset_x + col * (brick_width + brick_padding)
                y = brick_offset_y + row * (brick_height + brick_padding)
                brick = Brick(x, y, brick_width, brick_height, colors[row])
                self.bricks.append(brick)
        
        # Create score tracker
        self.score = Score()
        self.score.set_total_bricks(len(self.bricks))

    def _handle_events(self) -> None:
        """Handle Pygame events such as keyboard input and window closing."""
        for event in pygame.event.get():
            if event.type == pygame.QUIT:
                self.running = False

    def _update_game_state(self) -> None:
        """Update the game state including positions and collision detection."""
        if not self.ball or not self.paddle or not self.score:
            return
            
        # Move the ball
        self.ball.move()
        
        # Move the paddle (simple AI for demo purposes)
        # In a real game, this would be controlled by user input
        self.paddle.move(1)  # Move right for demo
        
        # Wall collision detection (left/right)
        if self.ball.x - self.ball.radius <= 0 or self.ball.x + self.ball.radius >= self.screen_width:
            self.ball.bounce(horizontal=True)
            
        # Wall collision detection (top)
        if self.ball.y - self.ball.radius <= 0:
            self.ball.bounce(vertical=True)
            
        # Paddle collision detection
        if check_collision(self.ball.rect, self.paddle.rect):
            self.ball.bounce(vertical=True)
            
        # Brick collision detection
        for brick in self.bricks:
            if not brick.is_destroyed() and check_collision(self.ball.rect, brick.rect):
                brick.destroy()
                self.ball.bounce(vertical=True)
                break  # Only handle one collision per frame
                
        # Update score
        self.score.update(self.bricks)
        
        # Check win condition
        if self.score.is_win():
            self.running = False

    def _draw_objects(self) -> None:
        """Draw all game objects to the screen."""
        # Fill screen with black
        self.screen.fill((0, 0, 0))
        
        # Draw ball
        if self.ball:
            pygame.draw.circle(
                self.screen,
                (255, 255, 255),
                (int(self.ball.x), int(self.ball.y)),
                self.ball.radius
            )
            
        # Draw paddle
        if self.paddle:
            pygame.draw.rect(
                self.screen,
                (255, 255, 255),
                self.paddle.rect
            )
            
        # Draw bricks
        for brick in self.bricks:
            if not brick.is_destroyed():
                pygame.draw.rect(
                    self.screen,
                    brick.color,
                    brick.rect
                )
                
        # Draw score
        font = pygame.font.Font(None, 36)
        score_text = font.render(f"Score: {self.score.get_score()}", True, (255, 255, 255))
        self.screen.blit(score_text, (10, 10))
        
        # Update display
        pygame.display.flip()

    def run(self) -> None:
        """
        Run the main game loop.
        
        This method initializes the game and runs until the game is closed
        or the win condition is met.
        """
        self.running = True
        
        while self.running:
            self._handle_events()
            self._update_game_state()
            self._draw_objects()
            self.clock.tick(60)  # 60 FPS
            
        # Clean up Pygame
        pygame.quit()