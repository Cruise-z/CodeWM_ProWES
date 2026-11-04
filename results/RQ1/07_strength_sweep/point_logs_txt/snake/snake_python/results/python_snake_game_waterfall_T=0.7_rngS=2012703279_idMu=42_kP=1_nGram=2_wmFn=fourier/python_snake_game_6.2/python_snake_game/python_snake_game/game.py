"""
Game orchestration module for the Snake Game.

This module implements the main Game class which orchestrates the game lifecycle,
managing the snake, food, and collision detection while handling game events
and rendering the game state.
"""

import pygame
from typing import Optional, Tuple

from .snake import Snake
from .food import Food
from .collision import Collision


class Game:
    """
    Main game class that orchestrates the Snake Game lifecycle.
    
    This class manages the game loop, user input, game state updates,
    and rendering of game elements.
    """
    
    def __init__(self, screen_width: int = 800, screen_height: int = 600, 
                 segment_size: int = 20):
        """
        Initialize the Game with specified screen dimensions and segment size.
        
        Args:
            screen_width: Width of the game screen in pixels.
            screen_height: Height of the game screen in pixels.
            segment_size: Size of each snake segment and food item in pixels.
        """
        # Initialize Pygame
        pygame.init()
        
        # Screen setup
        self.screen_width = screen_width
        self.screen_height = screen_height
        self.screen = pygame.display.set_mode((screen_width, screen_height))
        pygame.display.set_caption("Snake Game")
        
        # Game elements
        self.snake = Snake(segment_size=segment_size)
        self.food = Food(screen_width, screen_height, segment_size)
        self.segment_size = segment_size
        
        # Game state
        self.clock = pygame.time.Clock()
        self.running = True
        self.score = 0
        self.game_over = False
        
    def handle_events(self) -> None:
        """
        Handle user input events such as keyboard input for direction changes.
        """
        for event in pygame.event.get():
            if event.type == pygame.QUIT:
                self.running = False
            elif event.type == pygame.KEYDOWN:
                if not self.game_over:
                    if event.key == pygame.K_UP:
                        self.snake.change_direction("UP")
                    elif event.key == pygame.K_DOWN:
                        self.snake.change_direction("DOWN")
                    elif event.key == pygame.K_LEFT:
                        self.snake.change_direction("LEFT")
                    elif event.key == pygame.K_RIGHT:
                        self.snake.change_direction("RIGHT")
                else:
                    # Reset game on spacebar after game over
                    if event.key == pygame.K_SPACE:
                        self.reset_game()
    
    def update(self) -> None:
        """
        Update game state including snake movement, food collection, and collision checks.
        """
        if self.game_over:
            return
            
        # Move the snake
        self.snake.move()
        
        # Check for food collision
        snake_head = self.snake.get_head()
        food_position = self.food.get_position()
        
        if Collision.check_collision_with_food(
            snake_head, food_position, self.segment_size
        ):
            # Grow snake and generate new food
            self.snake.grow()
            self.food.generate_food()
            self.score += 10
        
        # Check for wall collision
        if Collision.check_collision_with_walls(
            snake_head, self.screen_width, self.screen_height, self.segment_size
        ):
            self.game_over = True
            
        # Check for self collision
        if Collision.check_collision_with_self(
            self.snake.get_body(), self.segment_size
        ):
            self.game_over = True
    
    def render(self) -> None:
        """
        Render all game elements to the screen.
        """
        # Fill screen with black
        self.screen.fill((0, 0, 0))
        
        # Draw game elements
        self.snake.draw(self.screen)
        self.food.draw(self.screen)
        
        # Draw score
        font = pygame.font.Font(None, 36)
        score_text = font.render(f"Score: {self.score}", True, (255, 255, 255))
        self.screen.blit(score_text, (10, 10))
        
        # Draw game over message if needed
        if self.game_over:
            game_over_font = pygame.font.Font(None, 72)
            game_over_text = game_over_font.render("GAME OVER", True, (255, 0, 0))
            restart_font = pygame.font.Font(None, 36)
            restart_text = restart_font.render("Press SPACE to restart", True, (255, 255, 255))
            
            # Center the text on screen
            game_over_rect = game_over_text.get_rect(center=(self.screen_width//2, self.screen_height//2 - 20))
            restart_rect = restart_text.get_rect(center=(self.screen_width//2, self.screen_height//2 + 20))
            
            self.screen.blit(game_over_text, game_over_rect)
            self.screen.blit(restart_text, restart_rect)
        
        # Update display
        pygame.display.flip()
    
    def reset_game(self) -> None:
        """
        Reset the game to its initial state.
        """
        self.snake = Snake(segment_size=self.segment_size)
        self.food.generate_food()
        self.score = 0
        self.game_over = False
    
    def run_game(self) -> Optional[str]:
        """
        Run the main game loop.
        
        Returns:
            Optional[str]: Game result status or None if game exits normally.
        """
        while self.running:
            self.handle_events()
            self.update()
            self.render()
            self.clock.tick(10)  # Control game speed (10 FPS)
        
        pygame.quit()
        return None