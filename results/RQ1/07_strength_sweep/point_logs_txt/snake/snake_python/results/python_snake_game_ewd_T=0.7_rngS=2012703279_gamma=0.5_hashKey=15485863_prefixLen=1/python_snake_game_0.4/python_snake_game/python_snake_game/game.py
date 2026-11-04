"""
Game orchestration module for the Python Snake Game.

This module implements the main game loop and orchestrates the
interaction between the snake, food, and collision detection systems.
"""

import pygame
from typing import Tuple, Optional
from python_snake_game.snake import Snake
from python_snake_game.food import Food
from python_snake_game.collision import Collision


class Game:
    """
    Main game class that orchestrates the Snake game lifecycle.
    
    This class manages the game state, handles user input, updates
    game objects, and renders the game screen.
    """
    
    def __init__(self, width: int = 800, height: int = 600, 
                 grid_width: int = 40, grid_height: int = 30,
                 segment_size: int = 20) -> None:
        """
        Initialize the game with specified dimensions and settings.
        
        Args:
            width: Width of the game window in pixels
            height: Height of the game window in pixels
            grid_width: Width of the game grid in segments
            grid_height: Height of the game grid in segments
            segment_size: Size of each grid segment in pixels
        """
        # Game window settings
        self.width = width
        self.height = height
        self.grid_width = grid_width
        self.grid_height = grid_height
        self.segment_size = segment_size
        
        # Initialize game objects
        self.snake = Snake(
            initial_position=(self.grid_width // 2 * segment_size, 
                             self.grid_height // 2 * segment_size),
            segment_size=segment_size
        )
        self.food = Food(grid_width, grid_height, segment_size)
        self.collision = Collision(grid_width, grid_height, segment_size)
        
        # Game state
        self.running = False
        self.score = 0
        self.game_over = False
        
        # Pygame setup
        self.screen = None
        self.clock = None
        
    def run_game(self) -> None:
        """
        Run the main game loop.
        
        This method initializes the Pygame environment and runs the
        continuous game loop until the game is exited.
        """
        # Initialize Pygame
        pygame.init()
        
        # Setup display
        self.screen = pygame.display.set_mode((self.width, self.height))
        pygame.display.set_caption("Python Snake Game")
        self.clock = pygame.time.Clock()
        
        # Set running flag
        self.running = True
        
        # Main game loop
        while self.running:
            # Handle events
            self._handle_events()
            
            # Update game state if not game over
            if not self.game_over:
                self._update_game_state()
            
            # Render everything
            self._render()
            
            # Control game speed
            self.clock.tick(10)  # 10 FPS for reasonable gameplay
            
        # Clean up
        pygame.quit()
        
    def _handle_events(self) -> None:
        """
        Handle Pygame events including user input and window closing.
        """
        for event in pygame.event.get():
            if event.type == pygame.QUIT:
                self.running = False
            elif event.type == pygame.KEYDOWN:
                if self.game_over and event.key == pygame.K_SPACE:
                    # Restart game if space is pressed after game over
                    self._restart_game()
                elif not self.game_over:
                    # Handle arrow key input for snake direction
                    if event.key == pygame.K_UP:
                        self.snake.change_direction((0, -1))
                    elif event.key == pygame.K_DOWN:
                        self.snake.change_direction((0, 1))
                    elif event.key == pygame.K_LEFT:
                        self.snake.change_direction((-1, 0))
                    elif event.key == pygame.K_RIGHT:
                        self.snake.change_direction((1, 0))
                        
    def _update_game_state(self) -> None:
        """
        Update the game state including snake movement and collision checks.
        """
        # Move the snake
        self.snake.move()
        
        # Check for collisions
        if (self.collision.check_wall_collision(self.snake) or 
            self.collision.check_self_collision(self.snake)):
            self.game_over = True
            return
            
        # Check for food collision
        if self.collision.check_food_collision(self.snake, self.food):
            # Grow snake and generate new food
            self.snake.grow()
            self.food.generate_food()
            self.score += 1
            
    def _render(self) -> None:
        """
        Render the game screen including all game objects.
        """
        # Fill background
        self.screen.fill((0, 0, 0))  # Black background
        
        # Draw snake
        for segment in self.snake.segments:
            pygame.draw.rect(
                self.screen,
                (0, 255, 0),  # Green color
                pygame.Rect(segment[0], segment[1], self.segment_size, self.segment_size)
            )
        
        # Draw food
        food_pos = self.food.get_position()
        pygame.draw.rect(
            self.screen,
            (255, 0, 0),  # Red color
            pygame.Rect(food_pos[0], food_pos[1], self.segment_size, self.segment_size)
        )
        
        # Draw score
        font = pygame.font.Font(None, 36)
        score_text = font.render(f"Score: {self.score}", True, (255, 255, 255))
        self.screen.blit(score_text, (10, 10))
        
        # Draw game over message if needed
        if self.game_over:
            game_over_font = pygame.font.Font(None, 72)
            game_over_text = game_over_font.render("GAME OVER", True, (255, 255, 255))
            restart_font = pygame.font.Font(None, 36)
            restart_text = restart_font.render("Press SPACE to restart", True, (255, 255, 255))
            
            # Center the text
            game_over_rect = game_over_text.get_rect(center=(self.width//2, self.height//2 - 30))
            restart_rect = restart_text.get_rect(center=(self.width//2, self.height//2 + 30))
            
            self.screen.blit(game_over_text, game_over_rect)
            self.screen.blit(restart_text, restart_rect)
        
        # Update display
        pygame.display.flip()
        
    def _restart_game(self) -> None:
        """
        Restart the game with initial state.
        """
        # Reset game state
        self.snake = Snake(
            initial_position=(self.grid_width // 2 * self.segment_size, 
                             self.grid_height // 2 * self.segment_size),
            segment_size=self.segment_size
        )
        self.food.generate_food()
        self.score = 0
        self.game_over = False