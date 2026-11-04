"""
Game lifecycle orchestration for the Brick Breaker game.

This module coordinates the game's main loop, entity updates,
collision detection, and rendering.
"""

import pygame
from typing import List, Tuple
from .ball import Ball
from .paddle import Paddle
from .brick import Brick
from .collision import (
    check_collision,
    handle_ball_brick_collision,
    handle_ball_paddle_collision,
    handle_wall_collision
)
from .score import Score


class Game:
    """Orchestrates the main game loop and coordinates all game entities."""

    def __init__(self, screen_width: int = 800, screen_height: int = 600) -> None:
        """
        Initialize the game with screen dimensions and create game entities.

        Args:
            screen_width: Width of the game screen (default: 800)
            screen_height: Height of the game screen (default: 600)
        """
        self.screen_width = screen_width
        self.screen_height = screen_height
        
        # Initialize Pygame
        pygame.init()
        
        # Create game window
        self.screen = pygame.display.set_mode((screen_width, screen_height))
        pygame.display.set_caption("Brick Breaker")
        
        # Create game clock
        self.clock = pygame.time.Clock()
        
        # Create game entities
        self.ball = Ball(
            x=screen_width // 2,
            y=screen_height // 2
        )
        
        self.paddle = Paddle(
            x=screen_width // 2 - 40,
            y=screen_height - 30
        )
        
        # Create bricks in a grid pattern
        self.bricks: List[Brick] = []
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
                
                # Alternate colors for visual appeal
                colors = [
                    (255, 0, 0),    # Red
                    (255, 165, 0),  # Orange
                    (255, 255, 0),  # Yellow
                    (0, 255, 0),    # Green
                    (0, 0, 255)     # Blue
                ]
                color = colors[row % len(colors)]
                
                self.bricks.append(Brick(x, y, brick_width, brick_height, color))
        
        # Initialize score
        self.score = Score()
        
        # Game state
        self.running = False

    def run(self) -> None:
        """
        Run the main game loop.
        
        This method handles events, updates game state, and renders the screen
        until the game is closed.
        """
        self.running = True
        
        while self.running:
            # Handle events
            for event in pygame.event.get():
                if event.type == pygame.QUIT:
                    self.running = False
            
            # Get keyboard input
            keys = pygame.key.get_pressed()
            
            # Move paddle based on key presses
            if keys[pygame.K_LEFT] or keys[pygame.K_a]:
                self.paddle.move('left', self.screen_width)
            if keys[pygame.K_RIGHT] or keys[pygame.K_d]:
                self.paddle.move('right', self.screen_width)
            
            # Update game state
            self.update()
            
            # Render everything
            self.draw()
            
            # Control game speed
            self.clock.tick(60)
        
        # Quit Pygame
        pygame.quit()

    def update(self) -> None:
        """
        Update all game entities and handle collisions.
        
        This method moves the ball, checks for collisions, updates the score,
        and handles game end conditions.
        """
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
                # Update score when a brick is destroyed
                self.score.update(self.bricks)
        
        # Check win condition
        if self.score.is_win(len(self.bricks)):
            # In a full implementation, this would trigger a win screen
            pass

    def draw(self) -> None:
        """
        Draw all game entities to the screen.
        
        This method clears the screen and redraws all visual elements.
        """
        # Fill the screen with black
        self.screen.fill((0, 0, 0))
        
        # Draw the ball
        pygame.draw.circle(
            self.screen,
            (255, 255, 255),
            (self.ball.rect.centerx, self.ball.rect.centery),
            self.ball.radius
        )
        
        # Draw the paddle
        pygame.draw.rect(
            self.screen,
            (255, 255, 255),
            self.paddle.rect
        )
        
        # Draw the bricks
        for brick in self.bricks:
            if not brick.destroyed:
                pygame.draw.rect(
                    self.screen,
                    brick.color,
                    brick.rect
                )
        
        # Draw the score
        font = pygame.font.Font(None, 36)
        score_text = font.render(f"Score: {self.score.value}", True, (255, 255, 255))
        self.screen.blit(score_text, (10, 10))
        
        # Update the display
        pygame.display.flip()