"""
Game lifecycle orchestration for the Brick Breaker game.

This module manages the main game loop, initializes game entities,
and coordinates the interaction between game components.
"""

import pygame
from typing import List, Optional
from .ball import Ball
from .paddle import Paddle
from .brick import Brick
from .collision import check_collision, handle_ball_paddle_collision, handle_ball_brick_collision
from .score import Score


class Game:
    """
    Main game controller that orchestrates the Brick Breaker gameplay.
    
    This class manages the game state, initializes game entities, runs the
    main game loop, and handles interactions between game components.
    """

    def __init__(self, screen_width: int = 800, screen_height: int = 600) -> None:
        """
        Initialize the Game instance.
        
        Args:
            screen_width: Width of the game screen (default: 800)
            screen_height: Height of the game screen (default: 600)
        """
        # Initialize Pygame
        pygame.init()
        
        # Screen setup
        self.screen_width = screen_width
        self.screen_height = screen_height
        self.screen = pygame.display.set_mode((screen_width, screen_height))
        pygame.display.set_caption("Brick Breaker")
        
        # Game entities
        self.ball: Optional[Ball] = None
        self.paddle: Optional[Paddle] = None
        self.bricks: List[Brick] = []
        self.score: Optional[Score] = None
        
        # Game state
        self.running = False
        self.clock = pygame.time.Clock()
        
        # Initialize game entities
        self._initialize_game()

    def _initialize_game(self) -> None:
        """Initialize all game entities and set up the initial game state."""
        # Create game entities
        self.ball = Ball(
            x=self.screen_width // 2,
            y=self.screen_height - 50,
            radius=10,
            speed_x=5.0,
            speed_y=-5.0
        )
        
        self.paddle = Paddle(
            x=self.screen_width // 2,
            y=self.screen_height - 20,
            width=80,
            height=10,
            speed=8.0
        )
        
        # Create bricks (5 rows, 10 columns)
        self.bricks.clear()
        brick_width = 75
        brick_height = 20
        brick_padding = 5
        start_x = brick_padding
        start_y = 50
        
        for row in range(5):
            for col in range(10):
                x = start_x + col * (brick_width + brick_padding)
                y = start_y + row * (brick_height + brick_padding)
                self.bricks.append(Brick(x, y, brick_width, brick_height))
        
        # Initialize score
        self.score = Score(initial_lives=3)

    def _handle_events(self) -> None:
        """Process Pygame events."""
        for event in pygame.event.get():
            if event.type == pygame.QUIT:
                self.running = False

    def _update(self) -> None:
        """Update game state including positions and collision detection."""
        if not self.ball or not self.paddle or not self.score:
            return
            
        # Move the ball
        self.ball.move()
        
        # Move the paddle (in a real game this would be controlled by input)
        # For now, we'll just move it slightly to demonstrate the concept
        self.paddle.move(0)  # No movement in this simplified version
        
        # Keep paddle in bounds
        self.paddle.keep_in_bounds(self.screen_width)
        
        # Wall collision handling
        if self.ball.rect.left <= 0 or self.ball.rect.right >= self.screen_width:
            self.ball.bounce(horizontal=True)
        if self.ball.rect.top <= 0:
            self.ball.bounce(vertical=True)
            
        # Ball-paddle collision
        if check_collision(self.ball, self.paddle):
            handle_ball_paddle_collision(self.ball, self.paddle)
            
        # Ball-brick collisions
        for brick in self.bricks:
            if not brick.is_destroyed() and check_collision(self.ball, brick):
                handle_ball_brick_collision(self.ball, brick)
                
        # Check if ball is below paddle (lose life)
        if self.ball.rect.bottom > self.screen_height:
            self.score.lose_life()
            # Reset ball position
            self.ball.rect.x = self.screen_width // 2 - self.ball.radius
            self.ball.rect.y = self.screen_height - 50
            self.ball.speed_x = 5.0
            self.ball.speed_y = -5.0
            
        # Update score based on destroyed bricks
        self.score.update(self.bricks)
        
        # Check win/lose conditions
        if self.score.is_game_over():
            self.running = False
        elif self.score.is_game_won():
            self.running = False

    def _draw(self) -> None:
        """Render all game entities to the screen."""
        # Clear screen
        self.screen.fill((0, 0, 0))
        
        # Draw ball
        if self.ball:
            pygame.draw.circle(
                self.screen,
                (255, 255, 255),
                self.ball.get_position(),
                self.ball.radius
            )
            
        # Draw paddle
        if self.paddle:
            pygame.draw.rect(
                self.screen,
                (0, 255, 0),
                self.paddle.rect
            )
            
        # Draw bricks
        for brick in self.bricks:
            if not brick.is_destroyed():
                pygame.draw.rect(
                    self.screen,
                    (255, 0, 0),
                    brick.rect
                )
                
        # Draw score
        font = pygame.font.Font(None, 36)
        score_text = font.render(f"Score: {self.score.get_score()}", True, (255, 255, 255))
        lives_text = font.render(f"Lives: {self.score.get_lives()}", True, (255, 255, 255))
        self.screen.blit(score_text, (10, 10))
        self.screen.blit(lives_text, (10, 50))
        
        # Update display
        pygame.display.flip()

    def run(self) -> None:
        """
        Run the main game loop.
        
        This method initializes the game state, enters the main loop,
        processes events, updates game state, and renders the display
        until the game ends.
        """
        self.running = True
        
        while self.running:
            self._handle_events()
            self._update()
            self._draw()
            self.clock.tick(60)  # 60 FPS
            
        # Clean up
        pygame.quit()