"""
Game module for the Brick Breaker game.

This module defines the Game class which orchestrates the game lifecycle,
managing the ball, paddle, bricks, and score.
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
    
    This class manages the game objects (ball, paddle, bricks), handles
    game logic (movement, collisions, scoring), and controls the game loop.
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
        
        # Initialize game objects
        self._initialize_game_objects()

    def _initialize_game_objects(self) -> None:
        """Initialize all game objects with default values."""
        # Create ball
        self.ball = Ball(
            x=self.screen_width // 2,
            y=self.screen_height // 2
        )
        
        # Create paddle
        self.paddle = Paddle(
            x=self.screen_width // 2,
            y=self.screen_height - 50
        )
        
        # Create bricks
        self.bricks = []
        brick_rows = 5
        brick_cols = 10
        brick_width = 75
        brick_height = 20
        brick_padding = 5
        brick_offset_x = 50
        brick_offset_y = 50
        
        # Calculate total width of bricks and padding
        total_brick_width = brick_cols * brick_width + (brick_cols - 1) * brick_padding
        
        # Center the brick wall
        start_x = (self.screen_width - total_brick_width) // 2
        
        # Create bricks
        for row in range(brick_rows):
            for col in range(brick_cols):
                x = start_x + col * (brick_width + brick_padding)
                y = brick_offset_y + row * (brick_height + brick_padding)
                
                # Different colors for different rows
                colors = [
                    (255, 0, 0),   # Red
                    (255, 165, 0), # Orange
                    (255, 255, 0), # Yellow
                    (0, 255, 0),   # Green
                    (0, 0, 255)    # Blue
                ]
                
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
        total_points = sum(brick.points for brick in self.bricks)
        self.score = Score()
        self.score.set_max_points(total_points)

    def _handle_events(self) -> None:
        """Handle pygame events."""
        for event in pygame.event.get():
            if event.type == pygame.QUIT:
                self.running = False

    def _update_game_state(self) -> None:
        """Update the game state including positions and collisions."""
        if not self.ball or not self.paddle or not self.score:
            return
            
        # Move the ball
        self.ball.move()
        
        # Move the paddle (simple AI for demo purposes)
        # In a real game, this would be controlled by player input
        # For now, we'll just move it side to side
        if self.ball.x < self.paddle.x:
            self.paddle.move(-1)
        elif self.ball.x > self.paddle.x:
            self.paddle.move(1)
        
        # Wall collisions
        if self.ball.x - self.ball.radius <= 0 or self.ball.x + self.ball.radius >= self.screen_width:
            self.ball.bounce(horizontal=True)
        if self.ball.y - self.ball.radius <= 0:
            self.ball.bounce(vertical=True)
            
        # Paddle collision
        if check_collision(self.ball, self.paddle):
            self.ball.bounce(vertical=True)
            
        # Brick collisions
        for brick in self.bricks:
            if not brick.is_destroyed() and check_collision(self.ball, brick):
                brick.destroy()
                self.ball.bounce(vertical=True)
                self.score.update(brick.points)
                break
                
        # Ball falls below paddle (lose condition)
        if self.ball.y - self.ball.radius > self.screen_height:
            # In a real game, this would trigger a loss
            pass

    def _render(self) -> None:
        """Render all game objects to the screen."""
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
        font = pygame.font.Font(None, 36)
        score_text = font.render(f"Score: {self.score.get_score()}", True, (255, 255, 255))
        self.screen.blit(score_text, (10, 10))
        
        # Update display
        pygame.display.flip()

    def run(self) -> None:
        """
        Run the main game loop.
        
        This method initializes the game and runs until the user closes
        the window or the game ends.
        """
        self.running = True
        
        while self.running:
            self._handle_events()
            self._update_game_state()
            self._render()
            
            # Control game speed
            self.clock.tick(60)
            
            # Check win condition
            if self.score and self.score.is_win():
                # Display win message
                font = pygame.font.Font(None, 72)
                win_text = font.render("YOU WIN!", True, (0, 255, 0))
                text_rect = win_text.get_rect(center=(self.screen_width//2, self.screen_height//2))
                self.screen.blit(win_text, text_rect)
                pygame.display.flip()
                pygame.time.wait(3000)  # Wait 3 seconds before ending
                self.running = False
                
        # Clean up
        pygame.quit()