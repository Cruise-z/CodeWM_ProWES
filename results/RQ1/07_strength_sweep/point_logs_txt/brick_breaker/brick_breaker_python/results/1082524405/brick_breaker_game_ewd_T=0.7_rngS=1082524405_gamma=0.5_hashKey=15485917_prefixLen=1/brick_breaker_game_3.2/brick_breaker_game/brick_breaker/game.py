"""
Game lifecycle orchestration for the brick breaker game.

This module manages the main game loop, coordinating all game entities
and handling the overall game state.
"""

import pygame
from typing import List
from .ball import Ball
from .paddle import Paddle
from .brick import Brick
from .collision import (
    handle_ball_paddle_collision,
    handle_ball_brick_collision,
    handle_wall_collisions
)
from .score import Score


class Game:
    """
    Main game class that orchestrates the brick breaker game lifecycle.
    
    This class manages the game loop, game entities, and overall game state.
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
        self.running = False
        self.clock = pygame.time.Clock()
        
        # Initialize game entities
        self.ball = Ball(screen_width // 2, screen_height // 2)
        self.paddle = Paddle(screen_width // 2, screen_height - 50)
        self.bricks: List[Brick] = []
        self.score = Score()
        
        # Create initial bricks
        self._create_bricks()

    def _create_bricks(self) -> None:
        """Create the initial set of bricks for the game."""
        # Clear existing bricks
        self.bricks.clear()
        
        # Define brick parameters
        brick_width = 75
        brick_height = 20
        brick_padding = 5
        rows = 5
        cols = 10
        
        # Create bricks in a grid pattern
        for row in range(rows):
            for col in range(cols):
                x = col * (brick_width + brick_padding) + brick_padding
                y = row * (brick_height + brick_padding) + brick_padding + 50
                # Use different colors for different rows
                colors = [(255, 0, 0), (255, 165, 0), (255, 255, 0), (0, 255, 0), (0, 0, 255)]
                color = colors[row % len(colors)]
                self.bricks.append(Brick(x, y, brick_width, brick_height, color))

    def handle_events(self) -> None:
        """
        Handle user input events.
        
        Processes keyboard input for paddle movement and game control.
        """
        for event in pygame.event.get():
            if event.type == pygame.QUIT:
                self.running = False
            elif event.type == pygame.KEYDOWN:
                if event.key == pygame.K_ESCAPE:
                    self.running = False

    def update(self) -> None:
        """
        Update game state.
        
        This method updates positions, handles collisions, and checks game conditions.
        """
        if not self.running:
            return
            
        # Move the ball
        self.ball.move()
        
        # Keep paddle in bounds
        self.paddle.keep_in_bounds(self.screen_width)
        
        # Handle collisions
        handle_wall_collisions(self.ball, self.screen_width, self.screen_height)
        handle_ball_paddle_collision(self.ball, self.paddle)
        
        # Check brick collisions
        for brick in self.bricks:
            if handle_ball_brick_collision(self.ball, brick):
                break  # Only process one collision per frame for simplicity
        
        # Update score
        self.score.update(self.bricks)
        
        # Check win condition
        if self.score.is_game_won(self.bricks):
            self.running = False

    def draw(self, screen: pygame.Surface) -> None:
        """
        Draw all game elements to the screen.
        
        Args:
            screen: Pygame surface to draw on
        """
        # Fill screen with black
        screen.fill((0, 0, 0))
        
        # Draw paddle
        pygame.draw.rect(screen, (255, 255, 255), self.paddle.rect)
        
        # Draw ball
        pygame.draw.circle(screen, (255, 255, 255), (int(self.ball.x), int(self.ball.y)), self.ball.radius)
        
        # Draw bricks
        for brick in self.bricks:
            if not brick.destroyed:
                pygame.draw.rect(screen, brick.color, brick.rect)
        
        # Draw score
        font = pygame.font.Font(None, 36)
        score_text = font.render(f"Score: {self.score.points}", True, (255, 255, 255))
        screen.blit(score_text, (10, 10))
        
        # Draw game over message if game is not running
        if not self.running:
            if self.score.is_game_won(self.bricks):
                game_over_text = font.render("You Win!", True, (255, 255, 255))
            else:
                game_over_text = font.render("Game Over", True, (255, 255, 255))
            screen.blit(game_over_text, (self.screen_width // 2 - 60, self.screen_height // 2))

    def run(self) -> None:
        """
        Run the main game loop.
        
        Initializes pygame, sets up the display, and runs the game until
        the user closes the window or presses ESC.
        """
        pygame.init()
        screen = pygame.display.set_mode((self.screen_width, self.screen_height))
        pygame.display.set_caption("Brick Breaker")
        
        self.running = True
        
        while self.running:
            self.handle_events()
            self.update()
            self.draw(screen)
            pygame.display.flip()
            self.clock.tick(60)
        
        pygame.quit()