"""
Game orchestration module for the Python Snake Game.

This module implements the main game loop and orchestrates the interaction
between the snake, food, and collision detection systems.
"""

import pygame
from typing import Optional, Tuple
from .snake import Snake
from .food import Food
from .collision import Collision


class Game:
    """Main game class that orchestrates the game lifecycle."""
    
    def __init__(self, grid_width: int = 20, grid_height: int = 15, 
                 initial_snake_length: int = 3, cell_size: int = 30):
        """
        Initialize the game with default parameters.
        
        Args:
            grid_width: Width of the game grid in cells.
            grid_height: Height of the game grid in cells.
            initial_snake_length: Initial length of the snake.
            cell_size: Size of each grid cell in pixels.
        """
        self.grid_width = grid_width
        self.grid_height = grid_height
        self.cell_size = cell_size
        
        # Initialize game objects
        self.snake = self._initialize_snake(initial_snake_length)
        self.food = Food(grid_width, grid_height)
        self.collision = Collision()
        
        # Game state
        self.score = 0
        self.game_over = False
        self.paused = False
        
    def _initialize_snake(self, length: int) -> Snake:
        """
        Initialize the snake with a given length at the center of the grid.
        
        Args:
            length: Initial length of the snake.
            
        Returns:
            Initialized Snake object.
        """
        # Start snake in the center of the grid
        start_x = self.grid_width // 2
        start_y = self.grid_height // 2
        
        # Create initial body segments
        initial_body = [(start_x - i, start_y) for i in range(length)]
        
        return Snake(initial_body)
        
    def handle_input(self, event: pygame.event.Event) -> None:
        """
        Handle user input events.
        
        Args:
            event: Pygame event object.
        """
        if event.type == pygame.KEYDOWN:
            # Handle arrow key presses for snake direction
            if event.key == pygame.K_UP and self.snake._direction != (0, 1):
                self.snake.change_direction((0, -1))
            elif event.key == pygame.K_DOWN and self.snake._direction != (0, -1):
                self.snake.change_direction((0, 1))
            elif event.key == pygame.K_LEFT and self.snake._direction != (1, 0):
                self.snake.change_direction((-1, 0))
            elif event.key == pygame.K_RIGHT and self.snake._direction != (-1, 0):
                self.snake.change_direction((1, 0))
            elif event.key == pygame.K_SPACE:
                self.paused = not self.paused
            elif event.key == pygame.K_r and self.game_over:
                self.restart_game()
                
    def update(self) -> None:
        """
        Update game state for one frame.
        """
        if self.game_over or self.paused:
            return
            
        # Move the snake
        self.snake.move()
        
        # Check for collisions
        collision_result = Collision.check_collision(
            self.snake, self.food, self.grid_width, self.grid_height
        )
        
        if collision_result["collided"]:
            if collision_result["type"] == "wall" or collision_result["type"] == "self":
                self.game_over = True
            elif collision_result["type"] == "food":
                # Snake ate food
                self.snake.grow()
                self.score += 10
                self.food.generate_food()
                
    def restart_game(self) -> None:
        """
        Restart the game with initial state.
        """
        self.snake = self._initialize_snake(3)
        self.food.generate_food()
        self.score = 0
        self.game_over = False
        self.paused = False
        
    def run_game(self) -> Optional[str]:
        """
        Run the main game loop.
        
        Returns:
            Optional[str]: Game result status or None if successful.
        """
        # Initialize pygame
        pygame.init()
        
        # Set up display
        screen = pygame.display.set_mode(
            (self.grid_width * self.cell_size, self.grid_height * self.cell_size)
        )
        pygame.display.set_caption("Python Snake Game")
        clock = pygame.time.Clock()
        
        # Main game loop
        running = True
        while running:
            # Handle events
            for event in pygame.event.get():
                if event.type == pygame.QUIT:
                    running = False
                else:
                    self.handle_input(event)
                    
            # Update game state
            self.update()
            
            # Draw everything
            screen.fill((0, 0, 0))  # Clear screen with black
            
            # Draw snake
            for segment in self.snake.get_body():
                rect = pygame.Rect(
                    segment[0] * self.cell_size,
                    segment[1] * self.cell_size,
                    self.cell_size,
                    self.cell_size
                )
                pygame.draw.rect(screen, (0, 255, 0), rect)  # Green snake
                
            # Draw food
            food_pos = self.food.get_position()
            food_rect = pygame.Rect(
                food_pos[0] * self.cell_size,
                food_pos[1] * self.cell_size,
                self.cell_size,
                self.cell_size
            )
            pygame.draw.rect(screen, (255, 0, 0), food_rect)  # Red food
            
            # Draw score
            font = pygame.font.Font(None, 36)
            score_text = font.render(f"Score: {self.score}", True, (255, 255, 255))
            screen.blit(score_text, (10, 10))
            
            # Draw game over message
            if self.game_over:
                game_over_font = pygame.font.Font(None, 72)
                game_over_text = game_over_font.render("GAME OVER", True, (255, 255, 255))
                restart_text = font.render("Press R to restart", True, (255, 255, 255))
                screen.blit(game_over_text, (self.grid_width * self.cell_size // 2 - 150, 
                                           self.grid_height * self.cell_size // 2 - 50))
                screen.blit(restart_text, (self.grid_width * self.cell_size // 2 - 100, 
                                         self.grid_height * self.cell_size // 2 + 20))
            
            # Draw pause message
            if self.paused:
                pause_font = pygame.font.Font(None, 72)
                pause_text = pause_font.render("PAUSED", True, (255, 255, 255))
                screen.blit(pause_text, (self.grid_width * self.cell_size // 2 - 100, 
                                       self.grid_height * self.cell_size // 2 - 50))
            
            # Update display
            pygame.display.flip()
            
            # Control game speed
            clock.tick(10)  # 10 FPS
            
        # Clean up
        pygame.quit()
        return None