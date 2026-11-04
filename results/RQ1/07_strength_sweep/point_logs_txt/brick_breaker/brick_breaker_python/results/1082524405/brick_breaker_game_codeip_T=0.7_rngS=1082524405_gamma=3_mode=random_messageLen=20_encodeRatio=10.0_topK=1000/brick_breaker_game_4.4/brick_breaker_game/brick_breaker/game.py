"""Game orchestration module for the Brick Breaker game."""

import pygame
from typing import List, Optional
from brick_breaker.ball import Ball
from brick_breaker.paddle import Paddle
from brick_breaker.brick import Brick
from brick_breaker.collision import check_collision, handle_ball_collision
from brick_breaker.score import Score


class Game:
    """Orchestrates the game loop and manages game entities.
    
    Attributes:
        screen_width (int): The width of the game screen.
        screen_height (int): The height of the game screen.
        ball (Ball): The game ball.
        paddle (Paddle): The player's paddle.
        bricks (List[Brick]): The list of bricks in the game.
        score (Score): The score tracker.
        running (bool): Flag indicating if the game is running.
    """

    def __init__(self, screen_width: int = 800, screen_height: int = 600) -> None:
        """Initialize the game with default screen dimensions.
        
        Args:
            screen_width (int): The width of the game screen. Defaults to 800.
            screen_height (int): The height of the game screen. Defaults to 600.
        """
        self.screen_width = screen_width
        self.screen_height = screen_height
        self.ball = Ball(screen_width // 2, screen_height // 2)
        self.paddle = Paddle(screen_width // 2, screen_height - 50)
        self.bricks: List[Brick] = []
        self.score = Score(self.bricks)
        self.running = False

    def _initialize_bricks(self) -> None:
        """Create and position the bricks for the game."""
        brick_width = 75
        brick_height = 20
        brick_padding = 5
        brick_rows = 5
        brick_cols = 10
        
        for row in range(brick_rows):
            for col in range(brick_cols):
                x = col * (brick_width + brick_padding) + brick_padding
                y = row * (brick_height + brick_padding) + 50
                # Alternate colors for visual appeal
                colors = [(255, 0, 0), (255, 165, 0), (255, 255, 0), 
                         (0, 255, 0), (0, 0, 255)]
                color = colors[row % len(colors)]
                self.bricks.append(Brick(x, y, brick_width, brick_height, color))
        
        # Update score with the new bricks
        self.score = Score(self.bricks)

    def _handle_input(self) -> None:
        """Handle keyboard input for paddle movement."""
        keys = pygame.key.get_pressed()
        direction = 0
        if keys[pygame.K_LEFT]:
            direction = -1
        if keys[pygame.K_RIGHT]:
            direction = 1
        self.paddle.move(direction)
        self.paddle.keep_in_bounds(self.screen_width)

    def _update_game_state(self) -> None:
        """Update the game state including ball movement and collisions."""
        # Move the ball
        self.ball.move()
        
        # Handle wall collisions
        if self.ball.rect.left <= 0 or self.ball.rect.right >= self.screen_width:
            self.ball.bounce(horizontal=True)
        if self.ball.rect.top <= 0:
            self.ball.bounce(vertical=True)
            
        # Handle paddle collision
        if check_collision(self.ball, self.paddle):
            handle_ball_collision(self.ball, self.paddle)
            
        # Handle brick collisions
        for brick in self.bricks:
            if check_collision(self.ball, brick):
                handle_ball_collision(self.ball, brick)
                self.score.update(brick)
                break  # Only process one collision per frame
                
        # Check for win condition
        if self.score.is_win():
            self.running = False

    def run(self) -> None:
        """Run the main game loop."""
        pygame.init()
        screen = pygame.display.set_mode((self.screen_width, self.screen_height))
        pygame.display.set_caption("Brick Breaker")
        clock = pygame.time.Clock()
        
        # Initialize bricks
        self._initialize_bricks()
        
        self.running = True
        while self.running:
            for event in pygame.event.get():
                if event.type == pygame.QUIT:
                    self.running = False
                    
            self._handle_input()
            self._update_game_state()
            
            # Drawing
            screen.fill((0, 0, 0))  # Clear screen with black
            
            # Draw ball
            pygame.draw.circle(screen, (255, 255, 255), 
                             (self.ball.rect.centerx, self.ball.rect.centery), 
                             self.ball.rect.width // 2)
            
            # Draw paddle
            pygame.draw.rect(screen, (255, 255, 255), self.paddle.rect)
            
            # Draw bricks
            for brick in self.bricks:
                if not brick.destroyed:
                    pygame.draw.rect(screen, brick.color, brick.rect)
            
            # Draw score
            font = pygame.font.Font(None, 36)
            score_text = font.render(f"Score: {self.score.points}", True, (255, 255, 255))
            screen.blit(score_text, (10, 10))
            
            pygame.display.flip()
            clock.tick(60)  # 60 FPS
            
        pygame.quit()