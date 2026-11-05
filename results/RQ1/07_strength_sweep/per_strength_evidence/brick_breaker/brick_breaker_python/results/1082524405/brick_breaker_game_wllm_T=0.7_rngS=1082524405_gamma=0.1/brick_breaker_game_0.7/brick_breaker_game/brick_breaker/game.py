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
    collision detection, scoring, and game over conditions.
    """

    def __init__(self, screen_width: int = 800, screen_height: int = 600) -> None:
        """
        Initialize the Game with default settings.
        
        Args:
            screen_width (int): Width of the game screen (default: 800)
            screen_height (int): Height of the game screen (default: 600)
        """
        # Initialize Pygame
        pygame.init()
        
        # Screen setup
        self.screen_width = screen_width
        self.screen_height = screen_height
        self.screen = pygame.display.set_mode((screen_width, screen_height))
        pygame.display.set_caption("Brick Breaker")
        
        # Game objects
        self.ball = Ball(screen_width // 2, screen_height // 2)
        self.paddle = Paddle(screen_width // 2, screen_height - 50)
        self.bricks: List[Brick] = []
        self.score = Score()
        
        # Game state
        self.running = False
        self.clock = pygame.time.Clock()
        
        # Create initial bricks
        self._create_bricks()

    def _create_bricks(self) -> None:
        """Create the initial set of bricks."""
        brick_rows = 5
        brick_cols = 10
        brick_width = 75
        brick_height = 20
        brick_padding = 5
        brick_offset_x = (self.screen_width - (brick_cols * (brick_width + brick_padding))) // 2
        brick_offset_y = 50
        
        self.bricks.clear()
        
        colors = [
            (255, 0, 0),   # Red
            (255, 165, 0), # Orange
            (255, 255, 0), # Yellow
            (0, 255, 0),   # Green
            (0, 0, 255)    # Blue
        ]
        
        for row in range(brick_rows):
            color = colors[row % len(colors)]
            for col in range(brick_cols):
                x = brick_offset_x + col * (brick_width + brick_padding)
                y = brick_offset_y + row * (brick_height + brick_padding)
                brick = Brick(x, y, brick_width, brick_height, color)
                self.bricks.append(brick)
        
        # Set total bricks for scoring
        self.score.set_total_bricks(len(self.bricks))

    def _handle_events(self) -> None:
        """Handle Pygame events."""
        for event in pygame.event.get():
            if event.type == pygame.QUIT:
                self.running = False

    def _update_game_state(self) -> None:
        """Update the game state including ball movement and collision detection."""
        # Move the ball
        self.ball.move()
        
        # Handle wall collisions
        if self.ball.rect.left <= 0 or self.ball.rect.right >= self.screen_width:
            self.ball.bounce(horizontal=True)
        if self.ball.rect.top <= 0:
            self.ball.bounce(vertical=True)
            
        # Handle bottom boundary (lose life)
        if self.ball.rect.bottom >= self.screen_height:
            self.score.lose_life()
            self.ball.reset_position(self.screen_width // 2, self.screen_height // 2)
            self.paddle.reset_position()
            
        # Handle paddle collision
        if check_collision(self.ball, self.paddle):
            self.ball.bounce(vertical=True)
            
        # Handle brick collisions
        for brick in self.bricks[:]:  # Create a copy to avoid modification during iteration
            if brick.visible and check_collision(self.ball, brick):
                self.ball.bounce(vertical=True)
                brick.destroy()
                self.score.destroy_brick()
                self.score.update()
                break  # Only process one collision per frame
                
        # Keep paddle in bounds
        self.paddle.keep_in_bounds(self.screen_width)
        
        # Check win condition
        if self.score.is_win():
            # In a real game, this would trigger a win state
            pass
            
        # Check game over condition
        if self.score.is_game_over():
            self.running = False

    def _draw_objects(self) -> None:
        """Draw all game objects to the screen."""
        # Fill screen with black
        self.screen.fill((0, 0, 0))
        
        # Draw ball
        pygame.draw.circle(
            self.screen,
            (255, 255, 255),
            (self.ball.rect.centerx, self.ball.rect.centery),
            self.ball.radius
        )
        
        # Draw paddle
        pygame.draw.rect(
            self.screen,
            (255, 255, 255),
            self.paddle.rect
        )
        
        # Draw bricks
        for brick in self.bricks:
            if brick.visible:
                pygame.draw.rect(
                    self.screen,
                    brick.color,
                    brick.rect
                )
                
        # Draw score
        font = pygame.font.Font(None, 36)
        score_text = font.render(f"Score: {self.score.value}", True, (255, 255, 255))
        self.screen.blit(score_text, (10, 10))
        
        # Draw lives
        lives_text = font.render(f"Lives: {self.score.lives}", True, (255, 255, 255))
        self.screen.blit(lives_text, (10, 50))
        
        # Update display
        pygame.display.flip()

    def run(self) -> None:
        """
        Run the main game loop.
        
        This method initializes the game state and runs until the game ends.
        """
        self.running = True
        
        # Main game loop
        while self.running:
            # Handle events
            self._handle_events()
            
            # Update game state
            self._update_game_state()
            
            # Draw everything
            self._draw_objects()
            
            # Control game speed
            self.clock.tick(60)
            
        # Clean up
        pygame.quit()