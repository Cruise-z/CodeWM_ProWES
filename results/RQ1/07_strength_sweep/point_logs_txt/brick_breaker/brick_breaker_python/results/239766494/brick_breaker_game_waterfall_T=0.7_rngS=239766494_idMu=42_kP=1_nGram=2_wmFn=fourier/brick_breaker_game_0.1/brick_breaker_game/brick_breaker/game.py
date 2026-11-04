"""Game orchestration module for the brick breaker game."""

import pygame
from typing import List, Tuple
from .ball import Ball
from .paddle import Paddle
from .brick import Brick
from .collision import handle_ball_collision
from .score import Score


class Game:
    """Orchestrates the game lifecycle and manages game entities."""

    def __init__(self, screen_width: int = 800, screen_height: int = 600):
        """Initialize the game with default screen dimensions.

        Args:
            screen_width: Width of the game screen.
            screen_height: Height of the game screen.
        """
        self.screen_width = screen_width
        self.screen_height = screen_height
        self.screen = None
        self.clock = None
        self.running = False
        
        # Initialize game entities
        self.ball = Ball(
            x=screen_width // 2,
            y=screen_height - 50,
            radius=10.0,
            speed=5.0
        )
        
        self.paddle = Paddle(
            x=screen_width // 2,
            y=screen_height - 20,
            width=100.0,
            height=15.0,
            speed=7.0
        )
        
        # Create bricks
        self.bricks: List[Brick] = []
        self._create_bricks()
        
        # Initialize score
        self.score = Score(initial_score=0)
        
        # Game state
        self.lives = 3
        
    def _create_bricks(self) -> None:
        """Create a grid of bricks at the top of the screen."""
        brick_width = 75.0
        brick_height = 20.0
        brick_padding = 5.0
        rows = 5
        cols = 10
        
        start_x = (self.screen_width - (cols * (brick_width + brick_padding) - brick_padding)) // 2
        start_y = 50
        
        for row in range(rows):
            for col in range(cols):
                x = start_x + col * (brick_width + brick_padding)
                y = start_y + row * (brick_height + brick_padding)
                brick = Brick(x, y, brick_width, brick_height, 10)
                self.bricks.append(brick)
                
    def run(self) -> str:
        """Run the main game loop.

        Returns:
            A message indicating the game outcome.
        """
        pygame.init()
        self.screen = pygame.display.set_mode((self.screen_width, self.screen_height))
        pygame.display.set_caption("Brick Breaker")
        self.clock = pygame.time.Clock()
        self.running = True
        
        while self.running:
            # Handle events
            for event in pygame.event.get():
                if event.type == pygame.QUIT:
                    self.running = False
                    
            # Handle input
            keys = pygame.key.get_pressed()
            if keys[pygame.K_LEFT]:
                self.paddle.move(-1)
            if keys[pygame.K_RIGHT]:
                self.paddle.move(1)
                
            # Move ball
            self.ball.move()
            
            # Handle collisions
            is_collision, score_change = handle_ball_collision(
                self.ball, 
                self.paddle, 
                self.bricks
            )
            
            # Update score
            if score_change > 0:
                self.score.update(score_change)
                
            # Check game state
            total_bricks = len(self.bricks)
            destroyed_bricks = sum(1 for brick in self.bricks if brick.is_destroyed())
            is_won, is_lost = self.score.get_game_state(
                total_bricks, 
                destroyed_bricks, 
                self.lives
            )
            
            # Handle ball out of bounds
            if self.ball.y > self.screen_height:
                self.lives -= 1
                if self.lives <= 0:
                    self.running = False
                else:
                    # Reset ball position
                    self.ball.set_position(
                        self.screen_width // 2,
                        self.screen_height - 50
                    )
                    self.ball.set_velocity(5.0, -5.0)
                    
            # Check win condition
            if is_won:
                self.running = False
                
            # Draw everything
            self.screen.fill((0, 0, 0))
            self._draw_entities()
            pygame.display.flip()
            self.clock.tick(60)
            
        pygame.quit()
        
        # Return appropriate message
        if is_won:
            return "Congratulations! You won the game!"
        elif is_lost:
            return "Game over! You ran out of lives."
        else:
            return "Game exited normally"
            
    def _draw_entities(self) -> None:
        """Draw all game entities on the screen."""
        # Draw ball
        pygame.draw.circle(
            self.screen,
            (255, 255, 255),
            (int(self.ball.x), int(self.ball.y)),
            int(self.ball.radius)
        )
        
        # Draw paddle
        paddle_bounds = self.paddle.get_bounds()
        pygame.draw.rect(
            self.screen,
            (0, 255, 0),
            (
                int(paddle_bounds[0]),
                int(paddle_bounds[1]),
                int(paddle_bounds[2] - paddle_bounds[0]),
                int(paddle_bounds[3] - paddle_bounds[1])
            )
        )
        
        # Draw bricks
        for brick in self.bricks:
            if not brick.is_destroyed():
                brick_bounds = brick.get_bounds()
                pygame.draw.rect(
                    self.screen,
                    (255, 0, 0),
                    (
                        int(brick_bounds[0]),
                        int(brick_bounds[1]),
                        int(brick_bounds[2] - brick_bounds[0]),
                        int(brick_bounds[3] - brick_bounds[1])
                    )
                )
                
        # Draw score
        font = pygame.font.Font(None, 36)
        score_text = font.render(f"Score: {self.score.get_score()}", True, (255, 255, 255))
        self.screen.blit(score_text, (10, 10))
        
        # Draw lives
        lives_text = font.render(f"Lives: {self.lives}", True, (255, 255, 255))
        self.screen.blit(lives_text, (10, 50))