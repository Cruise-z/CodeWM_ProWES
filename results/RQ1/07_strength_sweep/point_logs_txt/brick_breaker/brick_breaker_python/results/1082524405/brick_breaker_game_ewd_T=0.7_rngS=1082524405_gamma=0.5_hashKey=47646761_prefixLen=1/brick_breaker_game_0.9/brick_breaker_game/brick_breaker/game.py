"""
Game lifecycle orchestration for the Brick Breaker game.

This module manages the main game loop, initializes game components,
and coordinates the interaction between game entities.
"""

import pygame
from typing import List, Optional
from brick_breaker.ball import Ball
from brick_breaker.paddle import Paddle
from brick_breaker.brick import Brick
from brick_breaker.collision import check_collision, handle_ball_paddle_collision, handle_ball_brick_collision
from brick_breaker.score import Score


class Game:
    """
    Main game class that orchestrates the Brick Breaker gameplay.
    
    This class manages the game lifecycle, including initialization,
    game loop execution, and cleanup.
    """
    
    def __init__(self, screen_width: int = 800, screen_height: int = 600) -> None:
        """
        Initialize the game with default screen size.
        
        Args:
            screen_width: Width of the game screen (default: 800)
            screen_height: Height of the game screen (default: 600)
        """
        self.screen_width = screen_width
        self.screen_height = screen_height
        
        # Initialize Pygame
        pygame.init()
        
        # Create the game window
        self.screen = pygame.display.set_mode((screen_width, screen_height))
        pygame.display.set_caption("Brick Breaker")
        
        # Create game entities
        self.ball = Ball(400, 300, 10, 10)
        self.paddle = Paddle(360, 550, 80, 10)
        self.bricks: List[Brick] = []
        self.score = Score()
        
        # Initialize bricks
        self._initialize_bricks()
        
        # Set up game clock for consistent frame rate
        self.clock = pygame.time.Clock()
        
        # Game state
        self.running = False

    def _initialize_bricks(self) -> None:
        """Create and position the bricks for the game."""
        # Set up brick parameters
        brick_width = 75
        brick_height = 20
        brick_padding = 5
        rows = 5
        cols = 10
        
        # Set total bricks for scoring
        self.score.set_total_bricks(rows * cols)
        
        # Create bricks in a grid pattern
        for row in range(rows):
            for col in range(cols):
                x = col * (brick_width + brick_padding) + brick_padding
                y = row * (brick_height + brick_padding) + brick_padding + 50
                brick = Brick(x, y, brick_width, brick_height)
                self.bricks.append(brick)

    def run(self) -> None:
        """
        Run the main game loop.
        
        This method handles event processing, game state updates,
        and rendering until the game is closed.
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
                self.paddle.move(-6)
            if keys[pygame.K_RIGHT]:
                self.paddle.move(6)
            
            # Update game state
            self._update_game_state()
            
            # Render everything
            self._render()
            
            # Control game speed
            self.clock.tick(60)
        
        # Clean up
        pygame.quit()

    def _update_game_state(self) -> None:
        """Update the positions and states of all game entities."""
        # Move the ball
        self.ball.move()
        
        # Ball collision with walls
        if self.ball.rect.left <= 0 or self.ball.rect.right >= self.screen_width:
            self.ball.bounce("horizontal")
        if self.ball.rect.top <= 0:
            self.ball.bounce("vertical")
        
        # Ball collision with paddle
        if check_collision(self.ball, self.paddle):
            handle_ball_paddle_collision(self.ball, self.paddle)
        
        # Ball collision with bricks
        for brick in self.bricks[:]:  # Create a copy to avoid modification during iteration
            if brick.is_active and check_collision(self.ball, brick):
                handle_ball_brick_collision(self.ball, brick)
                self.score.update(10)
                break  # Only handle one collision per frame
        
        # Check if ball is below the screen (player loses a life)
        if self.ball.rect.top > self.screen_height:
            # Reset ball position
            self.ball.rect.x = 400
            self.ball.rect.y = 300
            # Reset velocity
            self.ball._velocity_x = 4.0
            self.ball._velocity_y = -4.0
        
        # Check win condition
        if self.score.is_win():
            print("Congratulations! You Win!")
            self.running = False

    def _render(self) -> None:
        """Render all game elements to the screen."""
        # Fill the screen with black
        self.screen.fill((0, 0, 0))
        
        # Draw the ball
        pygame.draw.rect(self.screen, (255, 255, 255), self.ball.rect)
        
        # Draw the paddle
        pygame.draw.rect(self.screen, (0, 255, 0), self.paddle.rect)
        
        # Draw the bricks
        for brick in self.bricks:
            if brick.is_active:
                pygame.draw.rect(self.screen, brick.color, brick.rect)
        
        # Draw the score
        font = pygame.font.Font(None, 36)
        score_text = font.render(f"Score: {self.score.value}", True, (255, 255, 255))
        self.screen.blit(score_text, (10, 10))
        
        # Update the display
        pygame.display.flip()