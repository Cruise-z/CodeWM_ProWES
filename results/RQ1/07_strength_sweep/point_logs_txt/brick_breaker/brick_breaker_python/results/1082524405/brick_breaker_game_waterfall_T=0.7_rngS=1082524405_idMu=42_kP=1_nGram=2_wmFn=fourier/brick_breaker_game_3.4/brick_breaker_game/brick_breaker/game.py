"""
Game lifecycle orchestration for the brick breaker game.

This module defines the main Game class which coordinates the game's
lifecycle, entities, and rules.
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
    Main game class that orchestrates the brick breaker game lifecycle.
    
    This class manages the game loop, entities (ball, paddle, bricks),
    collision detection, scoring, and game state.
    """

    def __init__(self, screen_width: int = 800, screen_height: int = 600):
        """
        Initialize the game with default settings.
        
        Args:
            screen_width: Width of the game window (default: 800)
            screen_height: Height of the game window (default: 600)
        """
        # Initialize pygame
        pygame.init()
        
        # Set up the display
        self.screen_width = screen_width
        self.screen_height = screen_height
        self.screen = pygame.display.set_mode((screen_width, screen_height))
        pygame.display.set_caption("Brick Breaker")
        
        # Set up game clock
        self.clock = pygame.time.Clock()
        
        # Initialize game entities
        self.ball = Ball(
            x=screen_width // 2,
            y=screen_height // 2,
            radius=10,
            speed_x=5.0,
            speed_y=-5.0
        )
        
        self.paddle = Paddle(
            x=screen_width // 2,
            y=screen_height - 50,
            width=100,
            height=15,
            speed=8.0
        )
        
        # Create bricks
        self.bricks: List[Brick] = []
        self._create_bricks()
        
        # Initialize score
        self.score = Score()
        self.score.set_total_bricks(len(self.bricks))
        
        # Game state
        self.running = False
        
    def _create_bricks(self) -> None:
        """Create the brick layout for the game."""
        brick_rows = 5
        brick_cols = 10
        brick_width = 75
        brick_height = 20
        brick_padding = 5
        brick_offset_x = 50
        brick_offset_y = 50
        
        for row in range(brick_rows):
            for col in range(brick_cols):
                x = brick_offset_x + col * (brick_width + brick_padding)
                y = brick_offset_y + row * (brick_height + brick_padding)
                
                # Different colors for different rows
                colors = [
                    (255, 0, 0),   # Red
                    (255, 165, 0), # Orange
                    (255, 255, 0), # Yellow
                    (0, 255, 0),   # Green
                    (0, 0, 255)    # Blue
                ]
                color = colors[row % len(colors)]
                
                brick = Brick(
                    x=x,
                    y=y,
                    width=brick_width,
                    height=brick_height,
                    color=color,
                    points=10
                )
                self.bricks.append(brick)

    def run(self) -> None:
        """
        Run the main game loop.
        
        This method handles the game lifecycle including input processing,
        updating game state, and rendering.
        """
        self.running = True
        
        while self.running:
            # Handle events
            for event in pygame.event.get():
                if event.type == pygame.QUIT:
                    self.running = False
                    
            # Handle continuous key presses for paddle movement
            keys = pygame.key.get_pressed()
            if keys[pygame.K_LEFT]:
                self.paddle.move(-1)
            if keys[pygame.K_RIGHT]:
                self.paddle.move(1)
                
            # Update game state
            self._update()
            
            # Render everything
            self._render()
            
            # Control game speed
            self.clock.tick(60)
            
        pygame.quit()

    def _update(self) -> None:
        """Update the game state for one frame."""
        # Move the ball
        self.ball.move()
        
        # Check wall collisions
        if self.ball.x - self.ball.radius <= 0 or self.ball.x + self.ball.radius >= self.screen_width:
            self.ball.bounce(horizontal=True)
        if self.ball.y - self.ball.radius <= 0:
            self.ball.bounce(vertical=True)
            
        # Check if ball goes below the paddle (lose condition)
        if self.ball.y > self.screen_height:
            # In a real implementation, this would trigger game over logic
            pass
            
        # Check paddle collision
        if check_collision(self.ball, self.paddle):
            # Calculate bounce angle based on where ball hits paddle
            paddle_center = self.paddle.rect.centerx
            ball_center = self.ball.x
            diff = (ball_center - paddle_center) / (self.paddle.width / 2)
            
            # Adjust vertical speed based on hit position
            self.ball.speed_y = -abs(self.ball.speed_y)  # Always bounce up
            self.ball.speed_x = diff * 5  # Horizontal speed based on hit position
            
        # Check brick collisions
        for brick in self.bricks:
            if not brick.destroyed and check_collision(self.ball, brick):
                brick.destroy()
                self.ball.bounce(vertical=True)
                break  # Only one collision per frame
                
        # Update score
        self.score.update(self.bricks)
        
        # Check win condition
        if self.score.is_win():
            # In a real implementation, this would trigger win logic
            pass

    def _render(self) -> None:
        """Render the current game state."""
        # Clear screen
        self.screen.fill((0, 0, 0))
        
        # Draw game elements
        self.ball.draw(self.screen)
        self.paddle.draw(self.screen)
        
        for brick in self.bricks:
            brick.draw(self.screen)
            
        # Draw score
        font = pygame.font.Font(None, 36)
        score_text = font.render(f"Score: {self.score.value}", True, (255, 255, 255))
        self.screen.blit(score_text, (10, 10))
        
        # Update display
        pygame.display.flip()