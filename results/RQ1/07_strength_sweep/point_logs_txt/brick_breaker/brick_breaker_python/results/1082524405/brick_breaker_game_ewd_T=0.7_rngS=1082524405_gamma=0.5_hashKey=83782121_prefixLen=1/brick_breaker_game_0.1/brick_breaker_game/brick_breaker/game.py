"""
Game module for the Brick Breaker game.

This module defines the Game class which orchestrates the game lifecycle,
managing the ball, paddle, bricks, and score.
"""

import pygame
from typing import List, Optional
from brick_breaker.ball import Ball
from brick_breaker.paddle import Paddle
from brick_breaker.brick import Brick
from brick_breaker.collision import check_collision
from brick_breaker.score import Score


class Game:
    """
    Orchestrates the Brick Breaker game lifecycle.
    
    This class manages the game state, including the ball, paddle, bricks,
    score, and game loop execution.
    """

    def __init__(self, screen_width: int = 800, screen_height: int = 600):
        """
        Initialize a new Game instance.
        
        Args:
            screen_width (int): Width of the game screen in pixels.
            screen_height (int): Height of the game screen in pixels.
        """
        # Initialize Pygame
        pygame.init()
        
        # Screen setup
        self.screen_width = screen_width
        self.screen_height = screen_height
        self.screen = pygame.display.set_mode((screen_width, screen_height))
        pygame.display.set_caption("Brick Breaker")
        
        # Game objects
        self.ball: Optional[Ball] = None
        self.paddle: Optional[Paddle] = None
        self.bricks: List[Brick] = []
        self.score: Optional[Score] = None
        
        # Game state
        self.running = False
        self.clock = pygame.time.Clock()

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
        brick_width = 75
        brick_height = 20
        brick_rows = 5
        brick_cols = 10
        brick_padding = 5
        brick_offset_x = (self.screen_width - (brick_cols * (brick_width + brick_padding))) // 2
        brick_offset_y = 50
        
        # Create bricks with different colors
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
                brick = Brick(
                    x=x,
                    y=y,
                    width=brick_width,
                    height=brick_height,
                    color=colors[row % len(colors)],
                    points=10
                )
                self.bricks.append(brick)
        
        # Create score
        self.score = Score()
        self.score.set_total_bricks(len(self.bricks))

    def _handle_input(self) -> None:
        """Handle keyboard input for paddle movement."""
        keys = pygame.key.get_pressed()
        direction = 0
        if keys[pygame.K_LEFT] or keys[pygame.K_a]:
            direction = -1
        elif keys[pygame.K_RIGHT] or keys[pygame.K_d]:
            direction = 1
        
        if self.paddle:
            self.paddle.move(direction)

    def _update_game_state(self) -> None:
        """Update the game state including ball movement and collision detection."""
        if not self.ball or not self.paddle:
            return
            
        # Move the ball
        self.ball.move()
        
        # Ball collision with walls
        if self.ball.x - self.ball.radius <= 0 or self.ball.x + self.ball.radius >= self.screen_width:
            self.ball.bounce(horizontal=True)
        if self.ball.y - self.ball.radius <= 0:
            self.ball.bounce(vertical=True)
            
        # Ball collision with paddle
        if check_collision(self.ball, self.paddle):
            self.ball.bounce(vertical=True)
            
        # Ball collision with bricks
        bricks_to_destroy = []
        for brick in self.bricks:
            if not brick.is_destroyed() and check_collision(self.ball, brick):
                bricks_to_destroy.append(brick)
                self.ball.bounce(vertical=True)
                break  # Only process one collision per frame
                
        # Destroy bricks
        for brick in bricks_to_destroy:
            if brick.destroy():
                if self.score:
                    self.score.add_points(brick.get_points())
                    self.score.increment_bricks_destroyed()
                    
        # Check if ball falls below paddle (loss condition)
        if self.ball.y > self.screen_height:
            # In a full implementation, this would trigger a loss
            pass

    def _draw_game_objects(self) -> None:
        """Draw all game objects on the screen."""
        # Clear screen
        self.screen.fill((0, 0, 0))
        
        # Draw ball
        if self.ball:
            pygame.draw.circle(
                self.screen,
                self.ball.color,
                (int(self.ball.x), int(self.ball.y)),
                self.ball.radius
            )
            
        # Draw paddle
        if self.paddle:
            pygame.draw.rect(
                self.screen,
                self.paddle.color,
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
        if self.score:
            font = pygame.font.Font(None, 36)
            score_text = font.render(f"Score: {self.score.get_score()}", True, (255, 255, 255))
            self.screen.blit(score_text, (10, 10))
            
        # Update display
        pygame.display.flip()

    def run(self) -> None:
        """
        Run the main game loop.
        
        This method initializes the game objects, handles input, updates
        the game state, and renders the game until the window is closed.
        """
        self._initialize_game_objects()
        self.running = True
        
        while self.running:
            # Handle events
            for event in pygame.event.get():
                if event.type == pygame.QUIT:
                    self.running = False
                    
            # Handle input
            self._handle_input()
            
            # Update game state
            self._update_game_state()
            
            # Draw everything
            self._draw_game_objects()
            
            # Control game speed
            self.clock.tick(60)
            
        # Quit Pygame
        pygame.quit()