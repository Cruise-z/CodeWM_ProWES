"""
Game lifecycle orchestration for the brick breaker game.

This module handles the main game loop, coordinating all game entities
and managing the overall game state.
"""

import pygame
from typing import List, Optional
from .ball import Ball
from .paddle import Paddle
from .brick import Brick
from .collision import (
    check_collision,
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
        Initialize the game with default settings.
        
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
        
        # Create bricks - 10 rows of 8 bricks
        self.bricks: List[Brick] = []
        brick_width = 75
        brick_height = 20
        brick_padding = 5
        start_x = (screen_width - (8 * (brick_width + brick_padding))) // 2
        start_y = 50
        
        for row in range(10):
            for col in range(8):
                x = start_x + col * (brick_width + brick_padding)
                y = start_y + row * (brick_height + brick_padding)
                # Alternate colors for visual appeal
                color = (255, 0, 0) if row % 2 == 0 else (0, 255, 0)
                self.bricks.append(Brick(x, y, brick_width, brick_height, color))
        
        self.score = Score()
        self.lives = 3

    def handle_events(self) -> None:
        """
        Handle user input events.
        
        Processes keyboard input for paddle movement and game controls.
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
        
        This method updates positions of game entities, checks for collisions,
        and handles game logic such as scoring and win/lose conditions.
        """
        if not self.running:
            return
            
        # Move the ball
        self.ball.move()
        
        # Handle wall collisions
        handle_wall_collisions(self.ball, self.screen_width, self.screen_height)
        
        # Keep paddle in bounds
        self.paddle.keep_in_bounds(self.screen_width)
        
        # Handle paddle collision
        handle_ball_paddle_collision(self.ball, self.paddle)
        
        # Check brick collisions
        bricks_destroyed = 0
        for brick in self.bricks:
            if handle_ball_brick_collision(self.ball, brick):
                self.score.update(10)  # Award points for destroying a brick
                bricks_destroyed += 1
        
        # Check if ball went below the paddle (lose a life)
        if self.ball.y > self.screen_height:
            self.lives -= 1
            # Reset ball position
            self.ball.x = self.screen_width // 2
            self.ball.y = self.screen_height // 2
            self.ball.speed_x = 4.0
            self.ball.speed_y = -4.0
            
            # Check if game is over due to losing all lives
            if self.lives <= 0:
                self.running = False
        
        # Check win condition
        if self.score.is_win(bricks_destroyed, len(self.bricks)):
            self.running = False

    def draw(self, screen: pygame.Surface) -> None:
        """
        Draw all game elements on the screen.
        
        Args:
            screen: Pygame surface to draw on
        """
        # Fill screen with black
        screen.fill((0, 0, 0))
        
        # Draw ball
        pygame.draw.circle(
            screen, 
            (255, 255, 255), 
            (int(self.ball.x), int(self.ball.y)), 
            self.ball.radius
        )
        
        # Draw paddle
        pygame.draw.rect(
            screen, 
            (255, 255, 255), 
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
        
        # Draw score and lives
        font = pygame.font.SysFont(None, 36)
        score_text = font.render(f"Score: {self.score.points}", True, (255, 255, 255))
        lives_text = font.render(f"Lives: {self.lives}", True, (255, 255, 255))
        screen.blit(score_text, (10, 10))
        screen.blit(lives_text, (10, 50))

    def run(self) -> None:
        """
        Run the main game loop.
        
        Initializes pygame, sets up the display, and runs the game until
        the user quits or the game ends.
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