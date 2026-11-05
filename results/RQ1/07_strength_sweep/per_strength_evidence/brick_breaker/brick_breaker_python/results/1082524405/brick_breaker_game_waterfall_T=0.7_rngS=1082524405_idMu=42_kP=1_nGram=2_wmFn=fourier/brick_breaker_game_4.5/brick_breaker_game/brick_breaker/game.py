"""
Game lifecycle orchestration for the brick breaker game.

This module handles the main game loop, coordinating the behavior of
the ball, paddle, bricks, and score tracking.
"""

import pygame
from typing import List, Tuple
from .ball import Ball
from .paddle import Paddle
from .brick import Brick
from .collision import (
    check_collision,
    handle_ball_paddle_collision,
    handle_ball_brick_collision,
    handle_wall_collision
)
from .score import Score


class Game:
    """
    Main game class that orchestrates the brick breaker gameplay.
    
    This class manages the game loop, entity interactions, and game state
    including score tracking and win/loss conditions.
    """

    def __init__(self, screen_width: int = 800, screen_height: int = 600) -> None:
        """
        Initialize the game with default screen dimensions.
        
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
        self.ball = Ball(screen_width // 2, screen_height // 2)
        self.paddle = Paddle(screen_width // 2 - 50, screen_height - 50)
        
        # Create bricks - 10 rows of 8 bricks
        self.bricks: List[Brick] = []
        brick_width = 75
        brick_height = 20
        brick_padding = 5
        start_x = (screen_width - (8 * (brick_width + brick_padding) - brick_padding)) // 2
        start_y = 50
        
        for row in range(10):
            for col in range(8):
                x = start_x + col * (brick_width + brick_padding)
                y = start_y + row * (brick_height + brick_padding)
                
                # Alternate colors for visual appeal
                if row % 2 == 0:
                    color = (255, 0, 0)  # Red
                else:
                    color = (0, 255, 0)  # Green
                    
                self.bricks.append(Brick(x, y, brick_width, brick_height, color))
        
        # Initialize score tracking
        self.score = Score()
        self.score.set_max_bricks(len(self.bricks))
        
        # Game state
        self.running = False
        self.clock = pygame.time.Clock()
        
    def run(self) -> str:
        """
        Run the main game loop.
        
        Returns:
            A string describing the game outcome ('win', 'loss', or 'quit')
        """
        self.running = True
        while self.running:
            # Handle events
            for event in pygame.event.get():
                if event.type == pygame.QUIT:
                    self.running = False
                elif event.type == pygame.KEYDOWN:
                    if event.key == pygame.K_ESCAPE:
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
        return self._get_game_result()
        
    def _update(self) -> None:
        """
        Update the game state for one frame.
        
        This method handles ball movement, collision detection, and score updates.
        """
        # Move the ball
        self.ball.move()
        
        # Handle collisions
        self._handle_collisions()
        
        # Update score
        self.score.update(self.bricks)
        
    def _handle_collisions(self) -> None:
        """
        Handle all collision scenarios in the game.
        
        This method checks for collisions between the ball and various game elements
        and responds appropriately.
        """
        # Wall collisions
        horizontal_bounce, vertical_bounce = handle_wall_collision(
            self.ball.rect, self.screen_width, self.screen_height
        )
        
        if horizontal_bounce or vertical_bounce:
            # Handle bouncing off walls
            if horizontal_bounce:
                self.ball.bounce(horizontal=True)
            if vertical_bounce:
                self.ball.bounce(vertical=True)
                
        # Paddle collision
        if handle_ball_paddle_collision(self.ball.rect, self.paddle.rect):
            # Adjust ball's vertical velocity based on where it hit the paddle
            self.ball.bounce(vertical=True)
            
        # Brick collisions
        for brick in self.bricks:
            if not brick.is_destroyed():
                if handle_ball_brick_collision(self.ball.rect, brick.rect):
                    brick.destroy()
                    self.ball.bounce(vertical=True)
                    
    def _render(self) -> None:
        """
        Render all game elements to the screen.
        
        This method clears the screen and draws all active game entities.
        """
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
        
        # Update display
        pygame.display.flip()
        
    def _get_game_result(self) -> str:
        """
        Determine the result of the game.
        
        Returns:
            A string describing the game outcome ('win', 'loss', or 'quit')
        """
        if self.score.is_win():
            return "win"
        elif self.score.is_loss(self.ball.y, self.screen_height):
            return "loss"
        else:
            return "quit"