"""
Game lifecycle orchestration for the Brick Breaker game.

This module manages the main game loop, coordinates game entities,
and handles the overall game state management.
"""

import pygame
from typing import List, Optional
from .ball import Ball
from .paddle import Paddle
from .brick import Brick
from .collision import check_collision, handle_ball_paddle_collision, handle_ball_brick_collision
from .score import Score


class Game:
    """Orchestrates the Brick Breaker game lifecycle and state management."""

    def __init__(self, screen_width: int = 800, screen_height: int = 600) -> None:
        """
        Initialize the game with default screen dimensions.

        Args:
            screen_width: Width of the game screen (default: 800)
            screen_height: Height of the game screen (default: 600)
        """
        self.screen_width = screen_width
        self.screen_height = screen_height
        
        # Initialize game entities
        self.ball = Ball(x=screen_width // 2, y=screen_height // 2)
        self.paddle = Paddle(
            x=screen_width // 2, 
            y=screen_height - 50
        )
        
        # Create bricks in a grid pattern
        self.bricks: List[Brick] = []
        brick_rows = 5
        brick_cols = 10
        brick_width = 75
        brick_height = 20
        brick_padding = 5
        start_x = (screen_width - (brick_cols * (brick_width + brick_padding))) // 2
        start_y = 50
        
        for row in range(brick_rows):
            for col in range(brick_cols):
                x = start_x + col * (brick_width + brick_padding)
                y = start_y + row * (brick_height + brick_padding)
                # Alternate colors for visual appeal
                color = (
                    255, 
                    100 + row * 20, 
                    100 + row * 10
                )
                self.bricks.append(Brick(x, y, brick_width, brick_height, color))
        
        # Initialize score system
        self.score = Score()
        
        # Game state
        self.running = False
        self.clock = pygame.time.Clock()

    def run(self) -> None:
        """
        Run the main game loop.
        
        Initializes pygame, handles events, updates game state,
        and renders the game until the user quits.
        """
        pygame.init()
        screen = pygame.display.set_mode((self.screen_width, self.screen_height))
        pygame.display.set_caption("Brick Breaker")
        
        self.running = True
        
        while self.running:
            # Handle events
            for event in pygame.event.get():
                if event.type == pygame.QUIT:
                    self.running = False
            
            # Update game state
            self._update()
            
            # Render game
            self._render(screen)
            
            # Control game speed
            self.clock.tick(60)
        
        pygame.quit()

    def _update(self) -> None:
        """
        Update the game state for one frame.
        
        Handles ball movement, collision detection, and game logic.
        """
        # Move the ball
        self.ball.move()
        
        # Move the paddle (simple AI for demo purposes)
        # In a real game, this would be controlled by user input
        if self.ball.rect.centerx < self.paddle.rect.centerx:
            self.paddle.move('left', self.screen_width)
        else:
            self.paddle.move('right', self.screen_width)
        
        # Check collisions
        # Ball with paddle
        if check_collision(self.ball, self.paddle):
            handle_ball_paddle_collision(self.ball, self.paddle)
        
        # Ball with bricks
        for brick in self.bricks:
            if not brick.destroyed and check_collision(self.ball, brick):
                handle_ball_brick_collision(self.ball, brick)
                break  # Only handle one collision per frame
        
        # Update score
        self.score.update(self.bricks)
        
        # Check win condition
        if self.score.is_win(self.bricks):
            print("Congratulations! You won!")
            self.running = False
        
        # Check if ball is out of bounds (loss condition)
        if self.ball.rect.top > self.screen_height:
            print("Game Over! You lost.")
            self.running = False

    def _render(self, screen: pygame.Surface) -> None:
        """
        Render the current game state to the screen.
        
        Args:
            screen: Pygame surface to draw on
        """
        # Clear screen
        screen.fill((0, 0, 0))
        
        # Draw game entities
        # Draw ball
        pygame.draw.circle(
            screen, 
            (255, 255, 255), 
            self.ball.rect.center, 
            self.ball.radius
        )
        
        # Draw paddle
        pygame.draw.rect(
            screen, 
            (0, 255, 0), 
            self.paddle.rect
        )
        
        # Draw bricks
        for brick in self.bricks:
            if not brick.destroyed:
                pygame.draw.rect(
                    screen, 
                    brick.color, 
                    brick.rect
                )
        
        # Draw score
        font = pygame.font.Font(None, 36)
        score_text = font.render(f"Score: {self.score.value}", True, (255, 255, 255))
        screen.blit(score_text, (10, 10))
        
        # Update display
        pygame.display.flip()