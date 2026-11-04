"""
Game module for the Brick Breaker game.

This module defines the Game class which orchestrates the game lifecycle,
managing the ball, paddle, bricks, and score.
"""

import pygame
from typing import List, Tuple
from .ball import Ball
from .paddle import Paddle
from .brick import Brick
from .collision import detect_collision, handle_ball_paddle_collision, handle_ball_brick_collision
from .score import Score


class Game:
    """
    Represents the main game class for Brick Breaker.
    
    This class manages the game state, including the ball, paddle, bricks,
    and score. It controls the game loop and handles interactions between
    game objects.
    """

    def __init__(self, screen_width: int = 800, screen_height: int = 600) -> None:
        """
        Initialize a new game instance.
        
        Args:
            screen_width: Width of the game window (default: 800)
            screen_height: Height of the game window (default: 600)
        """
        # Initialize pygame
        pygame.init()
        
        # Game window setup
        self.screen_width: int = screen_width
        self.screen_height: int = screen_height
        self.screen = pygame.display.set_mode((screen_width, screen_height))
        pygame.display.set_caption("Brick Breaker")
        
        # Game objects
        self.ball: Ball = Ball(screen_width // 2, screen_height // 2)
        self.paddle: Paddle = Paddle(screen_width // 2 - 50, screen_height - 50)
        self.bricks: List[Brick] = []
        self.score: Score = Score()
        
        # Game state
        self.lives: int = 3
        self.game_over: bool = False
        self.game_won: bool = False
        
        # Create bricks
        self._create_bricks()
        
        # Clock for controlling frame rate
        self.clock = pygame.time.Clock()

    def _create_bricks(self) -> None:
        """
        Create the brick layout for the game.
        
        Creates a grid of bricks at the top of the screen.
        """
        brick_width = 75
        brick_height = 20
        brick_padding = 5
        rows = 5
        cols = 10
        
        for row in range(rows):
            for col in range(cols):
                x = col * (brick_width + brick_padding) + brick_padding
                y = row * (brick_height + brick_padding) + brick_padding + 50
                self.bricks.append(Brick(x, y, brick_width, brick_height))

    def _handle_events(self) -> None:
        """
        Handle pygame events such as quitting and key presses.
        """
        for event in pygame.event.get():
            if event.type == pygame.QUIT:
                self.game_over = True

    def _handle_input(self) -> None:
        """
        Handle player input for paddle movement.
        """
        keys = pygame.key.get_pressed()
        if keys[pygame.K_LEFT]:
            self.paddle.move(-1)
        if keys[pygame.K_RIGHT]:
            self.paddle.move(1)
            
        # Keep paddle within screen bounds
        if self.paddle.x < 0:
            self.paddle.x = 0
        if self.paddle.x > self.screen_width - self.paddle.width:
            self.paddle.x = self.screen_width - self.paddle.width

    def _update_game_state(self) -> None:
        """
        Update the game state including ball movement and collision detection.
        """
        # Move the ball
        self.ball.move()
        
        # Ball collision with walls
        if self.ball.x - self.ball.radius <= 0 or self.ball.x + self.ball.radius >= self.screen_width:
            self.ball.bounce('horizontal')
        if self.ball.y - self.ball.radius <= 0:
            self.ball.bounce('vertical')
            
        # Ball collision with paddle
        if detect_collision(self.ball, self.paddle):
            handle_ball_paddle_collision(self.ball, self.paddle)
            
        # Ball collision with bricks
        for brick in self.bricks[:]:  # Create a copy to safely remove items during iteration
            if not brick.destroyed and detect_collision(self.ball, brick):
                handle_ball_brick_collision(self.ball, brick)
                self.score.update(10)
                break  # Only handle one collision per frame
                
        # Ball falls below paddle
        if self.ball.y > self.screen_height:
            self.lives -= 1
            if self.lives <= 0:
                self.game_over = True
            else:
                # Reset ball position
                self.ball.x = self.screen_width // 2
                self.ball.y = self.screen_height // 2
                self.ball.dx = 5.0
                self.ball.dy = -5.0
                
        # Check win condition
        bricks_destroyed = sum(1 for brick in self.bricks if brick.destroyed)
        if self.score.is_winner(bricks_destroyed, len(self.bricks)):
            self.game_won = True
            self.game_over = True

    def _draw_objects(self) -> None:
        """
        Draw all game objects on the screen.
        """
        # Fill screen with black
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
            (0, 255, 0), 
            (int(self.paddle.x), int(self.paddle.y), int(self.paddle.width), int(self.paddle.height))
        )
        
        # Draw bricks
        for brick in self.bricks:
            if not brick.destroyed:
                pygame.draw.rect(
                    self.screen, 
                    (255, 0, 0), 
                    (int(brick.x), int(brick.y), int(brick.width), int(brick.height))
                )
                
        # Draw score
        font = pygame.font.Font(None, 36)
        score_text = font.render(f"Score: {self.score.value}", True, (255, 255, 255))
        self.screen.blit(score_text, (10, 10))
        
        # Draw lives
        lives_text = font.render(f"Lives: {self.lives}", True, (255, 255, 255))
        self.screen.blit(lives_text, (10, 50))
        
        # Draw game over message
        if self.game_over:
            if self.game_won:
                message = "You Win!"
            else:
                message = "Game Over"
                
            font_large = pygame.font.Font(None, 72)
            game_over_text = font_large.render(message, True, (255, 255, 255))
            text_rect = game_over_text.get_rect(center=(self.screen_width//2, self.screen_height//2))
            self.screen.blit(game_over_text, text_rect)
            
        # Update display
        pygame.display.flip()

    def run(self) -> None:
        """
        Run the main game loop.
        
        This method handles the game lifecycle, including input processing,
        game state updates, and rendering.
        """
        running = True
        while running and not self.game_over:
            self._handle_events()
            self._handle_input()
            self._update_game_state()
            self._draw_objects()
            
            # Control game speed
            self.clock.tick(60)
            
        # Clean up pygame resources
        pygame.quit()