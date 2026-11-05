"""
Game lifecycle orchestration for the brick breaker game.

This module handles the main game loop, coordinating the behavior of
the ball, paddle, bricks, and score tracking.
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
    """
    Main game class that orchestrates the brick breaker gameplay.
    
    This class manages the game loop, updates game entities, and handles
    the overall game state including scoring and win/loss conditions.
    """

    def __init__(self, screen_width: int = 800, screen_height: int = 600) -> None:
        """
        Initialize the game with default settings.
        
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
        
        # Create game entities
        self.ball = Ball(screen_width // 2, screen_height // 2)
        self.paddle = Paddle(screen_width // 2 - 50, screen_height - 50)
        self.bricks: List[Brick] = []
        self.score = Score()
        
        # Initialize bricks
        self._initialize_bricks()
        
        # Game state
        self.running = False

    def _initialize_bricks(self) -> None:
        """Initialize the brick layout."""
        brick_rows = 5
        brick_cols = 10
        brick_width = 75
        brick_height = 20
        brick_padding = 5
        brick_offset_x = 50
        brick_offset_y = 50
        
        self.bricks.clear()
        
        for row in range(brick_rows):
            for col in range(brick_cols):
                x = brick_offset_x + col * (brick_width + brick_padding)
                y = brick_offset_y + row * (brick_height + brick_padding)
                
                # Alternate colors for visual appeal
                colors = [(255, 0, 0), (255, 165, 0), (255, 255, 0), (0, 255, 0), (0, 0, 255)]
                color = colors[row % len(colors)]
                
                self.bricks.append(Brick(x, y, brick_width, brick_height, color))

    def run(self) -> None:
        """
        Run the main game loop.
        
        This method controls the flow of the game, updating game state
        and rendering graphics until the game ends.
        """
        self.running = True
        
        while self.running:
            # Handle events
            for event in pygame.event.get():
                if event.type == pygame.QUIT:
                    self.running = False
                    
            # Handle paddle movement
            keys = pygame.key.get_pressed()
            if keys[pygame.K_LEFT]:
                self.paddle.move(-1)
            if keys[pygame.K_RIGHT]:
                self.paddle.move(1)
                
            # Update game state
            self._update()
            
            # Render everything
            self._render()
            
            # Control frame rate
            self.clock.tick(60)
            
        pygame.quit()

    def _update(self) -> None:
        """Update all game entities and handle collisions."""
        # Move the ball
        self.ball.move()
        
        # Handle wall collisions
        wall_collisions = handle_wall_collision(
            self.ball.rect, 
            self.screen_width, 
            self.screen_height
        )
        
        # Bounce off walls
        if wall_collisions['left'] or wall_collisions['right']:
            self.ball.bounce(horizontal=True)
        if wall_collisions['top']:
            self.ball.bounce(vertical=True)
        if wall_collisions['bottom']:
            # Lose a life if ball hits bottom
            self.score.lose_life()
            # Reset ball position
            self.ball = Ball(self.screen_width // 2, self.screen_height // 2)
            
        # Handle paddle collision
        if handle_ball_paddle_collision(self.ball.rect, self.paddle.rect):
            self.ball.bounce(vertical=True)
            
        # Handle brick collisions
        for brick in self.bricks:
            if not brick.is_destroyed():
                if handle_ball_brick_collision(self.ball.rect, brick.rect):
                    brick.destroy()
                    self.ball.bounce(vertical=True)
                    break  # Only one collision per frame
                    
        # Update score
        self.score.update(self.bricks)
        
        # Check win/loss conditions
        if self.score.is_win(self.bricks):
            print("You Win!")
            self.running = False
        elif self.score.is_loss():
            print("Game Over!")
            self.running = False

    def _render(self) -> None:
        """Render all game elements to the screen."""
        # Clear screen
        self.screen.fill((0, 0, 0))
        
        # Draw ball
        pygame.draw.circle(
            self.screen, 
            (255, 255, 255), 
            (int(self.ball.x), int(self.ball.y)), 
            int(self.ball.radius)
        )
        
        # Draw paddle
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
        
        # Draw lives
        lives_text = font.render(f"Lives: {self.score.get_lives()}", True, (255, 255, 255))
        self.screen.blit(lives_text, (10, 50))
        
        # Update display
        pygame.display.flip()