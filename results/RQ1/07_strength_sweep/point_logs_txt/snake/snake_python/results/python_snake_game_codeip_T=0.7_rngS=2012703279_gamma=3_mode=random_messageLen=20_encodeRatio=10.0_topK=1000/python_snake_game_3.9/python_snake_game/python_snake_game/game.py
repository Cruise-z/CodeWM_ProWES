"""
Game orchestration module for the Python Snake Game.

This module implements the main game loop and orchestrates the interaction
between the snake, food, and collision detection systems.
"""

import pygame
from typing import Optional, Tuple
from python_snake_game.snake import Snake
from python_snake_game.food import Food
from python_snake_game.collision import Collision


class Game:
    """Orchestrates the main game loop and game state management."""
    
    def __init__(self, width: int = 20, height: int = 15, cell_size: int = 30):
        """
        Initialize the game with specified dimensions and cell size.
        
        Args:
            width: Number of cells horizontally in the game grid.
            height: Number of cells vertically in the game grid.
            cell_size: Size of each cell in pixels.
        """
        self.width = width
        self.height = height
        self.cell_size = cell_size
        
        # Initialize game objects
        self.snake = Snake()
        self.food = Food(width, height)
        self.collision = Collision()
        
        # Game state
        self.score = 0
        self.game_over = False
        self.running = False
        
    def run_game(self) -> Optional[str]:
        """
        Run the main game loop.
        
        Returns:
            Optional[str]: Game result status or None if unsuccessful.
        """
        try:
            # Initialize pygame
            pygame.init()
            self.screen = pygame.display.set_mode(
                (self.width * self.cell_size, self.height * self.cell_size)
            )
            pygame.display.set_caption("Python Snake Game")
            clock = pygame.time.Clock()
            
            self.running = True
            while self.running:
                # Handle events
                for event in pygame.event.get():
                    if event.type == pygame.QUIT:
                        self.running = False
                    elif event.type == pygame.KEYDOWN:
                        self._handle_keydown(event.key)
                
                if not self.game_over:
                    # Update game state
                    self._update()
                
                # Render the game
                self._render()
                
                # Control game speed
                clock.tick(10)  # 10 FPS
                
            pygame.quit()
            return "Game ended successfully"
            
        except Exception as e:
            print(f"Error during game execution: {e}")
            return None
    
    def _handle_keydown(self, key: int) -> None:
        """
        Handle keyboard input for snake direction changes.
        
        Args:
            key: The pressed key code.
        """
        if key == pygame.K_UP:
            self.snake.change_direction((0, -1))
        elif key == pygame.K_DOWN:
            self.snake.change_direction((0, 1))
        elif key == pygame.K_LEFT:
            self.snake.change_direction((-1, 0))
        elif key == pygame.K_RIGHT:
            self.snake.change_direction((1, 0))
        elif key == pygame.K_r and self.game_over:
            # Restart game
            self._reset_game()
    
    def _update(self) -> None:
        """
        Update the game state for one frame.
        """
        # Move the snake
        self.snake.move()
        
        # Check for collisions
        collisions = Collision.check_all_collisions(
            self.snake, self.food, self.width, self.height
        )
        
        # Process collisions
        for collision_type in collisions:
            if collision_type == "food":
                self._handle_food_collision()
            elif collision_type == "self" or collision_type == "boundary":
                self._handle_game_over()
    
    def _handle_food_collision(self) -> None:
        """
        Handle the event when the snake eats food.
        """
        self.snake.grow()
        self.food.generate_food()
        self.score += 1
    
    def _handle_game_over(self) -> None:
        """
        Handle the game over condition.
        """
        self.game_over = True
    
    def _reset_game(self) -> None:
        """
        Reset the game to its initial state.
        """
        self.snake.reset()
        self.food.generate_food()
        self.score = 0
        self.game_over = False
    
    def _render(self) -> None:
        """
        Render the current game state to the screen.
        """
        # Fill the screen with black
        self.screen.fill((0, 0, 0))
        
        # Draw the snake
        for pos in self.snake.get_body_positions():
            rect = pygame.Rect(
                pos[0] * self.cell_size,
                pos[1] * self.cell_size,
                self.cell_size,
                self.cell_size
            )
            pygame.draw.rect(self.screen, (0, 255, 0), rect)
        
        # Draw the food
        food_pos = self.food.get_position()
        food_rect = pygame.Rect(
            food_pos[0] * self.cell_size,
            food_pos[1] * self.cell_size,
            self.cell_size,
            self.cell_size
        )
        pygame.draw.rect(self.screen, (255, 0, 0), food_rect)
        
        # Draw score
        font = pygame.font.Font(None, 36)
        score_text = font.render(f"Score: {self.score}", True, (255, 255, 255))
        self.screen.blit(score_text, (10, 10))
        
        # Draw game over message
        if self.game_over:
            game_over_font = pygame.font.Font(None, 72)
            game_over_text = game_over_font.render("GAME OVER", True, (255, 255, 255))
            restart_text = font.render("Press R to restart", True, (255, 255, 255))
            
            # Center the text
            game_over_rect = game_over_text.get_rect(center=(self.width * self.cell_size // 2, self.height * self.cell_size // 2 - 20))
            restart_rect = restart_text.get_rect(center=(self.width * self.cell_size // 2, self.height * self.cell_size // 2 + 20))
            
            self.screen.blit(game_over_text, game_over_rect)
            self.screen.blit(restart_text, restart_rect)
        
        # Update the display
        pygame.display.flip()