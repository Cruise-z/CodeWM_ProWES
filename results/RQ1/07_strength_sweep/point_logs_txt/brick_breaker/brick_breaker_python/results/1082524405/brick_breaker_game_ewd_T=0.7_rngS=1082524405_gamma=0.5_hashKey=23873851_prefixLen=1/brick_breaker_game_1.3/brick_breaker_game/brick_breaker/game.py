"""
Game lifecycle orchestration for the Brick Breaker game.

This module manages the main game loop, initializes game entities,
and coordinates the interaction between game components.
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
    handle_wall_collisions
)
from .score import Score


class Game:
    """
    Main game class that orchestrates the Brick Breaker game lifecycle.
    
    This class manages the game state, initializes entities, and controls
    the main game loop including rendering and event handling.
    """
    
    def __init__(self, screen_width: int = 800, screen_height: int = 600) -> None:
        """
        Initialize the game with default screen dimensions.
        
        Args:
            screen_width: Width of the game screen in pixels
            screen_height: Height of the game screen in pixels
        """
        self.screen_width: int = screen_width
        self.screen_height: int = screen_height
        
        # Initialize Pygame
        pygame.init()
        
        # Create the game window
        self.screen = pygame.display.set_mode((screen_width, screen_height))
        pygame.display.set_caption("Brick Breaker")
        
        # Clock for controlling frame rate
        self.clock = pygame.time.Clock()
        
        # Game entities
        self.ball: Ball = Ball(
            x=screen_width // 2,
            y=screen_height // 2,
            dx=5,
            dy=-5
        )
        
        self.paddle: Paddle = Paddle(
            x=screen_width // 2 - 50,
            y=screen_height - 50,
            width=100,
            height=10
        )
        
        # Create bricks (5 rows, 10 columns)
        self.bricks: List[Brick] = []
        brick_width = 75
        brick_height = 20
        brick_padding = 5
        start_x = (screen_width - (10 * (brick_width + brick_padding))) // 2
        
        for row in range(5):
            for col in range(10):
                x = start_x + col * (brick_width + brick_padding)
                y = 50 + row * (brick_height + brick_padding)
                brick = Brick(x, y, brick_width, brick_height, points=10)
                self.bricks.append(brick)
        
        # Score tracking
        self.score: Score = Score()
        
        # Game state
        self.running: bool = True
        self.game_over: bool = False
        self.win: bool = False

    def _handle_events(self) -> None:
        """Handle Pygame events such as quitting and keyboard input."""
        for event in pygame.event.get():
            if event.type == pygame.QUIT:
                self.running = False

    def _handle_input(self) -> None:
        """Process keyboard input for paddle movement."""
        keys = pygame.key.get_pressed()
        direction = 0
        
        if keys[pygame.K_LEFT]:
            direction = -1
        elif keys[pygame.K_RIGHT]:
            direction = 1
            
        self.paddle.move(direction)

    def _update_game_state(self) -> None:
        """
        Update the game state including ball movement and collision detection.
        
        This method handles all game logic including:
        - Moving the ball
        - Checking collisions with paddle, bricks, and walls
        - Updating score
        - Checking win/lose conditions
        """
        # Move the ball
        self.ball.move()
        
        # Handle wall collisions
        handle_wall_collisions(self.ball, self.screen_width, self.screen_height)
        
        # Handle paddle collision
        handle_ball_paddle_collision(self.ball, self.paddle)
        
        # Handle brick collisions
        for brick in self.bricks:
            if not brick.destroyed:
                if handle_ball_brick_collision(self.ball, brick):
                    self.score.update(brick.points)
        
        # Check win condition
        destroyed_bricks = sum(1 for brick in self.bricks if brick.destroyed)
        if self.score.is_win(len(self.bricks), destroyed_bricks):
            self.win = True
            self.game_over = True
        
        # Check lose condition
        if self.score.is_loss(self.ball.y, self.paddle.y):
            self.game_over = True

    def _render(self) -> None:
        """Render all game objects to the screen."""
        # Fill the screen with black
        self.screen.fill((0, 0, 0))
        
        # Draw the paddle
        pygame.draw.rect(
            self.screen,
            (255, 255, 255),
            (self.paddle.x, self.paddle.y, self.paddle.width, self.paddle.height)
        )
        
        # Draw the ball
        pygame.draw.circle(
            self.screen,
            (255, 255, 255),
            (int(self.ball.x), int(self.ball.y)),
            self.ball.radius
        )
        
        # Draw the bricks
        for brick in self.bricks:
            if not brick.destroyed:
                pygame.draw.rect(
                    self.screen,
                    (255, 0, 0),
                    (brick.x, brick.y, brick.width, brick.height)
                )
        
        # Draw the score
        font = pygame.font.Font(None, 36)
        score_text = font.render(f"Score: {self.score.value}", True, (255, 255, 255))
        self.screen.blit(score_text, (10, 10))
        
        # Draw win/lose message
        if self.game_over:
            if self.win:
                text = "You Win!"
            else:
                text = "Game Over"
            
            font = pygame.font.Font(None, 72)
            text_surface = font.render(text, True, (255, 255, 255))
            text_rect = text_surface.get_rect(center=(self.screen_width//2, self.screen_height//2))
            self.screen.blit(text_surface, text_rect)
        
        # Update the display
        pygame.display.flip()

    def run(self) -> None:
        """
        Run the main game loop.
        
        This method controls the flow of the game, including event handling,
        game state updates, and rendering until the game is over.
        """
        while self.running:
            self._handle_events()
            if not self.game_over:
                self._handle_input()
                self._update_game_state()
            self._render()
            self.clock.tick(60)  # 60 FPS

    def __del__(self) -> None:
        """Clean up Pygame resources when the game object is destroyed."""
        pygame.quit()