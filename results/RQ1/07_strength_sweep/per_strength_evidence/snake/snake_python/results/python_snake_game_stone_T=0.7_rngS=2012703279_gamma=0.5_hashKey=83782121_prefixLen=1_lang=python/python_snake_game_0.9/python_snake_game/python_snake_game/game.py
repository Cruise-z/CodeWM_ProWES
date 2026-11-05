"""
Game orchestration module for the Python Snake Game.

This module implements the main game loop and orchestrates the interaction
between the snake, food, and collision detection systems.
"""

from typing import Tuple, Optional
import pygame
from python_snake_game.snake import Snake
from python_snake_game.food import Food
from python_snake_game.collision import Collision


class Game:
    """
    Main game class that orchestrates the Snake game lifecycle.
    
    This class manages the game state, handles user input, updates game objects,
    and controls the main game loop.
    """

    def __init__(self, screen_width: int = 800, screen_height: int = 600,
                 segment_size: int = 20) -> None:
        """
        Initialize the Game with screen dimensions and segment size.
        
        Args:
            screen_width: Width of the game screen in pixels
            screen_height: Height of the game screen in pixels
            segment_size: Size of each snake segment and grid cell
        """
        self.screen_width = screen_width
        self.screen_height = screen_height
        self.segment_size = segment_size
        
        # Initialize game objects
        self.snake = Snake(segment_size=segment_size)
        self.food = Food(grid_width=screen_width // segment_size,
                        grid_height=screen_height // segment_size,
                        segment_size=segment_size)
        self.collision = Collision(screen_width=screen_width,
                                  screen_height=screen_height,
                                  segment_size=segment_size)
        
        # Game state
        self.running = False
        self.score = 0
        self.clock = pygame.time.Clock()
        
        # Setup display
        self.screen = pygame.display.set_mode((screen_width, screen_height))
        pygame.display.set_caption("Python Snake Game")
        self.font = pygame.font.Font(None, 36)

    def handle_input(self) -> None:
        """
        Handle user input for changing snake direction.
        
        Processes keyboard events to change the snake's movement direction.
        """
        for event in pygame.event.get():
            if event.type == pygame.QUIT:
                self.running = False
            elif event.type == pygame.KEYDOWN:
                if event.key == pygame.K_UP:
                    self.snake.change_direction((0, -1))
                elif event.key == pygame.K_DOWN:
                    self.snake.change_direction((0, 1))
                elif event.key == pygame.K_LEFT:
                    self.snake.change_direction((-1, 0))
                elif event.key == pygame.K_RIGHT:
                    self.snake.change_direction((1, 0))

    def update(self) -> None:
        """
        Update game state for one frame.
        
        Moves the snake, checks for collisions, and handles food consumption.
        """
        # Move the snake
        self.snake.move()
        
        # Check for food collision
        if self.collision.check_collision(self.snake, self.food):
            self.snake.grow()
            self.food.generate_food()
            self.score += 10
            
        # Check for boundary collision
        if self.collision.check_boundary_collision(self.snake):
            self.running = False
            
        # Check for self collision
        if self.collision.check_self_collision(self.snake):
            self.running = False

    def draw(self) -> None:
        """
        Draw all game elements to the screen.
        
        Renders the snake, food, and score display.
        """
        # Fill screen with black background
        self.screen.fill((0, 0, 0))
        
        # Draw snake
        for segment in self.snake.segments:
            segment_rect = pygame.Rect(segment[0], segment[1], 
                                     self.segment_size, self.segment_size)
            pygame.draw.rect(self.screen, (0, 255, 0), segment_rect)
            
        # Draw food
        food_rect = self.food.get_rect()
        pygame.draw.rect(self.screen, (255, 0, 0), food_rect)
        
        # Draw score
        score_text = self.font.render(f"Score: {self.score}", True, (255, 255, 255))
        self.screen.blit(score_text, (10, 10))
        
        # Update display
        pygame.display.flip()

    def run_game(self) -> None:
        """
        Run the main game loop.
        
        Initializes the game state and continues running until the game ends.
        """
        self.running = True
        
        while self.running:
            self.handle_input()
            self.update()
            self.draw()
            self.clock.tick(10)  # Control game speed (10 FPS)