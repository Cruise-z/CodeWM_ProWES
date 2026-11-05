"""Game orchestration module for the brick breaker game."""

import pygame
from typing import List, Optional
from brick_breaker.ball import Ball
from brick_breaker.paddle import Paddle
from brick_breaker.brick import Brick
from brick_breaker.collision import check_collision, handle_ball_paddle_collision, handle_ball_brick_collision
from brick_breaker.score import Score


class Game:
    """Orchestrates the game lifecycle and manages game entities."""

    def __init__(self, screen_width: int = 800, screen_height: int = 600):
        """Initialize the game with default settings.
        
        Args:
            screen_width: Width of the game screen.
            screen_height: Height of the game screen.
        """
        self.screen_width = screen_width
        self.screen_height = screen_height
        
        # Initialize game entities
        self.ball = Ball()
        self.paddle = Paddle()
        self.bricks: List[Brick] = []
        self.score = Score()
        
        # Create initial bricks
        self._create_bricks()

    def _create_bricks(self) -> None:
        """Create the initial set of bricks."""
        brick_width = 75
        brick_height = 20
        brick_padding = 5
        brick_rows = 5
        brick_cols = 10
        
        # Calculate starting x and y positions to center the bricks
        total_width = brick_cols * (brick_width + brick_padding) - brick_padding
        start_x = (self.screen_width - total_width) // 2
        start_y = 50
        
        for row in range(brick_rows):
            for col in range(brick_cols):
                x = start_x + col * (brick_width + brick_padding)
                y = start_y + row * (brick_height + brick_padding)
                # Different colors for different rows
                colors = [
                    (255, 0, 0),   # Red
                    (255, 165, 0), # Orange
                    (255, 255, 0), # Yellow
                    (0, 255, 0),   # Green
                    (0, 0, 255)    # Blue
                ]
                color = colors[row % len(colors)]
                self.bricks.append(Brick((x, y), brick_width, brick_height, color))

    def run(self) -> None:
        """Run the main game loop."""
        pygame.init()
        screen = pygame.display.set_mode((self.screen_width, self.screen_height))
        pygame.display.set_caption("Brick Breaker")
        clock = pygame.time.Clock()
        
        running = True
        while running:
            # Handle events
            for event in pygame.event.get():
                if event.type == pygame.QUIT:
                    running = False
            
            # Update game state
            self._update()
            
            # Draw everything
            screen.fill((0, 0, 0))  # Clear screen with black
            self._draw(screen)
            
            pygame.display.flip()
            clock.tick(60)  # 60 FPS
        
        pygame.quit()
    
    def _update(self) -> None:
        """Update game state including ball movement, collisions, and scoring."""
        # Move the ball
        self.ball.move()
        
        # Move the paddle (in a real game this would respond to input)
        # For this implementation, we'll just keep it stationary
        # In a full implementation, this would be controlled by user input
        
        # Keep paddle within bounds
        self.paddle.clamp_to_bounds(self.screen_width)
        
        # Check for collisions with walls
        self._handle_wall_collisions()
        
        # Check for collisions with paddle
        if check_collision(self.ball, self.paddle):
            handle_ball_paddle_collision(self.ball, self.paddle)
        
        # Check for collisions with bricks
        for brick in self.bricks:
            if not brick.destroyed and check_collision(self.ball, brick):
                handle_ball_brick_collision(self.ball, brick)
                break  # Only handle one collision per frame for simplicity
        
        # Update score
        self.score.update(self.bricks)
        
        # Check win condition
        if self.score.check_win_condition(self.bricks):
            # In a real game, this would show a win screen
            pass

    def _handle_wall_collisions(self) -> None:
        """Handle ball collisions with screen boundaries."""
        # Left and right walls
        if self.ball.position[0] - self.ball.radius <= 0:
            self.ball.bounce(horizontal=True)
            self.ball.position[0] = self.ball.radius  # Prevent sticking
        elif self.ball.position[0] + self.ball.radius >= self.screen_width:
            self.ball.bounce(horizontal=True)
            self.ball.position[0] = self.screen_width - self.ball.radius  # Prevent sticking
        
        # Top wall
        if self.ball.position[1] - self.ball.radius <= 0:
            self.ball.bounce(vertical=True)
            self.ball.position[1] = self.ball.radius  # Prevent sticking
        
        # Bottom wall - game over condition
        if self.ball.position[1] + self.ball.radius >= self.screen_height:
            # Reset ball position for simplicity in this implementation
            self.ball.position = [400, 300]
            self.ball.velocity = [5, -5]

    def _draw(self, screen: pygame.Surface) -> None:
        """Draw all game entities on the screen."""
        # Draw ball
        pygame.draw.circle(screen, self.ball.color, 
                          (int(self.ball.position[0]), int(self.ball.position[1])), 
                          self.ball.radius)
        
        # Draw paddle
        pygame.draw.rect(screen, self.paddle.color, self.paddle.rect)
        
        # Draw bricks
        for brick in self.bricks:
            if not brick.destroyed:
                pygame.draw.rect(screen, brick.color, brick.rect)
        
        # Draw score
        font = pygame.font.Font(None, 36)
        score_text = font.render(f"Score: {self.score.value}", True, (255, 255, 255))
        screen.blit(score_text, (10, 10))