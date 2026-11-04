"""
Game orchestration module for the Snake Game.

This module implements the main game loop and manages the interaction
between the snake, food, and collision detection systems.
"""

from typing import Tuple
import pygame
from python_snake_game.snake import Snake
from python_snake_game.food import Food
from python_snake_game.collision import Collision


class Game:
    """
    Manages the overall game state and execution flow.
    
    This class orchestrates the game components including the snake,
    food generation, and collision detection to create a complete
    Snake Game experience.
    """
    
    def __init__(self, screen_width: int = 800, screen_height: int = 600, 
                 grid_width: int = 40, grid_height: int = 30, 
                 segment_size: int = 20) -> None:
        """
        Initialize a new Game instance.
        
        Args:
            screen_width: The width of the game screen in pixels
            screen_height: The height of the game screen in pixels
            grid_width: The width of the game grid in segments
            grid_height: The height of the game grid in segments
            segment_size: The size of each grid segment in pixels
        """
        # Game configuration
        self.screen_width = screen_width
        self.screen_height = screen_height
        self.grid_width = grid_width
        self.grid_height = grid_height
        self.segment_size = segment_size
        
        # Initialize game components
        self.snake = Snake(
            initial_position=(grid_width // 2 * segment_size, 
                             grid_height // 2 * segment_size),
            segment_size=segment_size
        )
        self.food = Food(grid_width, grid_height, segment_size)
        self.collision = Collision(screen_width, screen_height, segment_size)
        
        # Game state
        self.running = False
        self.score = 0
        self.clock = pygame.time.Clock()
        
        # Create the game window
        self.screen = pygame.display.set_mode((screen_width, screen_height))
        pygame.display.set_caption("Snake Game")
    
    def run_game(self) -> str:
        """
        Run the main game loop.
        
        Returns:
            A string indicating the final game result ("quit", "wall", "self")
        """
        # Initialize pygame
        pygame.init()
        
        # Set up the game clock
        self.clock = pygame.time.Clock()
        
        # Mark game as running
        self.running = True
        
        # Main game loop
        while self.running:
            # Handle events
            for event in pygame.event.get():
                if event.type == pygame.QUIT:
                    self.running = False
                    return "quit"
                elif event.type == pygame.KEYDOWN:
                    # Handle keyboard input for snake direction
                    if event.key == pygame.K_UP:
                        self.snake.change_direction((0, -1))
                    elif event.key == pygame.K_DOWN:
                        self.snake.change_direction((0, 1))
                    elif event.key == pygame.K_LEFT:
                        self.snake.change_direction((-1, 0))
                    elif event.key == pygame.K_RIGHT:
                        self.snake.change_direction((1, 0))
            
            # Update game state
            self._update()
            
            # Draw everything
            self._draw()
            
            # Control game speed
            self.clock.tick(10)  # 10 FPS
        
        # Clean up
        pygame.quit()
        return "quit"
    
    def _update(self) -> None:
        """
        Update the game state for one frame.
        
        This method handles snake movement, collision detection,
        and food consumption logic.
        """
        # Move the snake
        self.snake.move()
        
        # Check for collisions
        collision_type = self.collision.check_collision(self.snake, self.food)
        
        # Handle different collision types
        if collision_type == "food":
            # Grow the snake and generate new food
            self.snake.grow()
            self.food.generate_food()
            self.score += 1
        elif collision_type == "wall" or collision_type == "self":
            # End the game
            self.running = False
    
    def _draw(self) -> None:
        """
        Draw all game elements to the screen.
        
        This method renders the snake, food, and score on the game display.
        """
        # Fill the screen with black background
        self.screen.fill((0, 0, 0))
        
        # Draw the snake
        for segment in self.snake.body:
            segment_rect = self.snake.get_rect(segment)
            pygame.draw.rect(self.screen, (0, 255, 0), segment_rect)
        
        # Draw the food
        food_rect = self.food.get_rect()
        pygame.draw.rect(self.screen, (255, 0, 0), food_rect)
        
        # Draw the score
        font = pygame.font.Font(None, 36)
        score_text = font.render(f"Score: {self.score}", True, (255, 255, 255))
        self.screen.blit(score_text, (10, 10))
        
        # Update the display
        pygame.display.flip()
    
    def reset_game(self) -> None:
        """
        Reset the game to its initial state.
        
        This method resets the snake, food, and score while keeping
        the same game configuration.
        """
        self.snake.reset(
            initial_position=(self.grid_width // 2 * self.segment_size, 
                             self.grid_height // 2 * self.segment_size)
        )
        self.food.reset()
        self.score = 0
        self.running = False