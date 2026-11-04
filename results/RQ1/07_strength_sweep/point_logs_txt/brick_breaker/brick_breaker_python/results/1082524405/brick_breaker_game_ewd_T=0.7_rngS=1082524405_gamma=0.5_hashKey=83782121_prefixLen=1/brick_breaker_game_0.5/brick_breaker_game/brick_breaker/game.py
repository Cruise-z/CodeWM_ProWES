"""
Game lifecycle orchestration for the Brick Breaker game.

This module manages the main game loop, coordinates game entities,
and handles the overall game state.
"""

import pygame
from typing import List, Tuple
from .ball import Ball
from .paddle import Paddle
from .brick import Brick
from .collision import check_collision, check_paddle_collision, check_wall_collision
from .score import Score


class Game:
    """
    Main game class that orchestrates the Brick Breaker gameplay.
    
    This class manages the game loop, updates game state, and handles
    interactions between game entities.
    """

    def __init__(self, screen_width: int = 800, screen_height: int = 600):
        """
        Initialize the game with default settings.
        
        Args:
            screen_width: Width of the game screen (default: 800)
            screen_height: Height of the game screen (default: 600)
        """
        # Initialize Pygame
        pygame.init()
        
        # Screen dimensions
        self.screen_width = screen_width
        self.screen_height = screen_height
        
        # Create game window
        self.screen = pygame.display.set_mode((screen_width, screen_height))
        pygame.display.set_caption("Brick Breaker")
        
        # Game clock for controlling frame rate
        self.clock = pygame.time.Clock()
        
        # Game entities
        self.ball = Ball(
            x=screen_width // 2,
            y=screen_height // 2,
            radius=10.0
        )
        
        self.paddle = Paddle(
            x=screen_width // 2 - 50,
            y=screen_height - 30,
            width=100,
            height=20,
            speed=8.0
        )
        
        # Create bricks
        self.bricks: List[Brick] = []
        self._create_bricks()
        
        # Score tracking
        self.score = Score()
        self.score.set_total_bricks(len(self.bricks))
        
        # Game state
        self.lives = 3
        self.running = True

    def _create_bricks(self) -> None:
        """
        Create the brick layout for the game.
        
        Creates a grid of bricks at the top of the screen.
        """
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
                brick = Brick(x, y, brick_width, brick_height, 10)
                self.bricks.append(brick)

    def _handle_input(self) -> None:
        """
        Handle keyboard input for paddle movement.
        """
        keys = pygame.key.get_pressed()
        
        if keys[pygame.K_LEFT] or keys[pygame.K_a]:
            self.paddle.move('left', self.screen_width)
        if keys[pygame.K_RIGHT] or keys[pygame.K_d]:
            self.paddle.move('right', self.screen_width)

    def _update_game_state(self) -> None:
        """
        Update the game state including ball movement and collision detection.
        """
        # Move the ball
        self.ball.move()
        
        # Check wall collisions
        wall_collisions = check_wall_collision(
            self.ball, 
            self.screen_width, 
            self.screen_height
        )
        
        # Handle wall collisions
        if wall_collisions['left'] or wall_collisions['right']:
            self.ball.bounce('horizontal')
        if wall_collisions['top']:
            self.ball.bounce('vertical')
        if wall_collisions['bottom']:
            # Lose a life
            self.lives -= 1
            # Reset ball position
            self.ball.x = self.screen_width // 2
            self.ball.y = self.screen_height // 2
            self.ball.speed_x = 5.0
            self.ball.speed_y = -5.0
            
        # Check paddle collision
        if check_paddle_collision(self.ball, self.paddle):
            self.ball.bounce('vertical')
            
        # Check brick collisions
        for brick in self.bricks:
            if not brick.destroyed and check_collision(self.ball, brick):
                brick.destroy()
                self.ball.bounce('vertical')
                self.score.update(brick.points)
                break  # Only handle one collision per frame

    def _check_game_over(self) -> None:
        """
        Check if the game is over (win or lose conditions).
        """
        if self.score.is_win():
            self.running = False
        elif self.score.is_loss(self.lives):
            self.running = False

    def run(self) -> None:
        """
        Run the main game loop.
        
        This method controls the game execution flow, handling input,
        updating game state, and rendering the display.
        """
        while self.running:
            # Handle events
            for event in pygame.event.get():
                if event.type == pygame.QUIT:
                    self.running = False
                    
            # Handle input
            self._handle_input()
            
            # Update game state
            self._update_game_state()
            
            # Check game over conditions
            self._check_game_over()
            
            # Render everything
            self._render()
            
            # Control game speed
            self.clock.tick(60)

    def _render(self) -> None:
        """
        Render the game state to the screen.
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
            (self.paddle.x, self.paddle.y, self.paddle.width, self.paddle.height)
        )
        
        # Draw bricks
        for brick in self.bricks:
            if not brick.destroyed:
                pygame.draw.rect(
                    self.screen, 
                    (255, 0, 0), 
                    (brick.x, brick.y, brick.width, brick.height)
                )
        
        # Draw score
        font = pygame.font.Font(None, 36)
        score_text = font.render(f"Score: {self.score.value}", True, (255, 255, 255))
        self.screen.blit(score_text, (10, 10))
        
        # Draw lives
        lives_text = font.render(f"Lives: {self.lives}", True, (255, 255, 255))
        self.screen.blit(lives_text, (10, 50))
        
        # Update display
        pygame.display.flip()