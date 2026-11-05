"""
Game lifecycle orchestration for the brick breaker game.

This module manages the main game loop, initializes game components,
and coordinates the interaction between game entities.
"""

import pygame
from typing import List, Tuple
from brick_breaker.ball import Ball
from brick_breaker.paddle import Paddle
from brick_breaker.brick import Brick
from brick_breaker.collision import (
    handle_ball_paddle_collision,
    handle_ball_brick_collision,
    handle_wall_collision
)
from brick_breaker.score import Score


class Game:
    """Main game class that orchestrates the brick breaker game lifecycle."""

    def __init__(self, screen_width: int = 800, screen_height: int = 600) -> None:
        """
        Initialize the game with default screen dimensions.

        Args:
            screen_width: Width of the game screen (default: 800)
            screen_height: Height of the game screen (default: 600)
        """
        # Initialize pygame
        pygame.init()
        
        # Screen setup
        self.screen_width = screen_width
        self.screen_height = screen_height
        self.screen = pygame.display.set_mode((screen_width, screen_height))
        pygame.display.set_caption("Brick Breaker")
        
        # Clock for controlling frame rate
        self.clock = pygame.time.Clock()
        
        # Game entities
        self.ball = Ball(screen_width // 2, screen_height // 2)
        self.paddle = Paddle(screen_width // 2, screen_height - 50)
        self.bricks: List[Brick] = []
        self.score = Score()
        
        # Create initial bricks
        self._create_bricks()
        
        # Game state
        self.running = False

    def _create_bricks(self) -> None:
        """Create the initial set of bricks for the game."""
        # Clear existing bricks
        self.bricks.clear()
        
        # Define brick layout parameters
        brick_width = 75
        brick_height = 20
        brick_padding = 5
        rows = 5
        cols = 10
        
        # Calculate starting position to center bricks
        start_x = (self.screen_width - (cols * (brick_width + brick_padding))) // 2
        start_y = 50
        
        # Create bricks in a grid pattern
        for row in range(rows):
            for col in range(cols):
                x = start_x + col * (brick_width + brick_padding)
                y = start_y + row * (brick_height + brick_padding)
                
                # Alternate colors for visual appeal
                colors = [(255, 0, 0), (255, 165, 0), (255, 255, 0), 
                         (0, 255, 0), (0, 0, 255)]
                color = colors[row % len(colors)]
                
                brick = Brick(x, y, brick_width, brick_height, color)
                self.bricks.append(brick)

    def run(self) -> None:
        """
        Run the main game loop.
        
        This method initializes the game and enters the main event loop,
        handling updates, drawing, and quitting.
        """
        self.running = True
        
        while self.running:
            # Handle events
            for event in pygame.event.get():
                if event.type == pygame.QUIT:
                    self.running = False
            
            # Update game state
            self.update()
            
            # Draw everything
            self.draw()
            
            # Control frame rate
            self.clock.tick(60)
        
        # Clean up
        pygame.quit()

    def update(self) -> bool:
        """
        Update game state for one frame.
        
        Returns:
            True if game should continue running, False if it should quit
        """
        # Handle paddle movement
        keys = pygame.key.get_pressed()
        if keys[pygame.K_LEFT]:
            self.paddle.move('left')
        if keys[pygame.K_RIGHT]:
            self.paddle.move('right')
        
        # Move the ball
        self.ball.move()
        
        # Handle collisions
        # Wall collisions
        handle_wall_collision(self.ball, self.screen_width, self.screen_height)
        
        # Ball-paddle collision
        handle_ball_paddle_collision(self.ball, self.paddle)
        
        # Ball-brick collisions
        for brick in self.bricks:
            if handle_ball_brick_collision(self.ball, brick):
                # Update score when a brick is hit
                self.score.update(10)
        
        # Check win condition
        if self.score.is_win(len(self.bricks)):
            # In a real implementation, we might show a win screen here
            pass
        
        # Check loss condition
        if self.score.is_loss(self.ball.y, self.screen_height):
            # In a real implementation, we might show a game over screen here
            pass
        
        return True

    def draw(self) -> None:
        """Draw all game elements to the screen."""
        # Fill the screen with black
        self.screen.fill((0, 0, 0))
        
        # Draw the paddle
        pygame.draw.rect(self.screen, (255, 255, 255), self.paddle.rect)
        
        # Draw the ball
        pygame.draw.circle(self.screen, (255, 255, 255), 
                          (int(self.ball.x), int(self.ball.y)), 
                          self.ball.radius)
        
        # Draw the bricks
        for brick in self.bricks:
            if not brick.is_destroyed():
                pygame.draw.rect(self.screen, brick.color, brick.rect)
        
        # Draw the score
        font = pygame.font.Font(None, 36)
        score_text = font.render(f"Score: {self.score.get_score()}", True, (255, 255, 255))
        self.screen.blit(score_text, (10, 10))
        
        # Update the display
        pygame.display.flip()